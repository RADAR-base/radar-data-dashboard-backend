/*
 *
 *  *  Copyright 2026 The Hyve
 *  *
 *  *  Licensed under the Apache License, Version 2.0 (the "License");
 *  *  you may not use this file except in compliance with the License.
 *  *  You may obtain a copy of the License at
 *  *
 *  *    http://www.apache.org/licenses/LICENSE-2.0
 *  *
 *  *  Unless required by applicable law or agreed to in writing, software
 *  *  distributed under the License is distributed on an "AS IS" BASIS,
 *  *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  *  See the License for the specific language governing permissions and
 *  *  limitations under the License.
 *
 */

package org.radarbase.datadashboard.backend.domain.hibernate

import org.hibernate.boot.model.naming.Identifier
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.mockito.kotlin.mock

class CamelCaseToUppercaseColumnNamingStrategyTest {
    private val strategy = CamelCaseToUppercaseColumnNamingStrategy()
    private val jdbcEnvironment: JdbcEnvironment = mock()

    @Test
    fun `table name stays lowercase to match the JDBC sink table`() {
        val physical = strategy.toPhysicalTableName(Identifier.toIdentifier("observation"), jdbcEnvironment)
        assertEquals("observation", physical?.text)
    }

    @Test
    fun `column names are uppercased with underscores`() {
        val physical = strategy.toPhysicalColumnName(Identifier.toIdentifier("observationTime"), jdbcEnvironment)
        assertEquals("OBSERVATION_TIME", physical?.text)
    }
}
