package com.acme.finance.kit.table;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class TablesTest {
    @Test
    void rejectsRowsOfTheWrongWidth() {
        Table grid = Tables.newTable("Totals", new ArrayList<>(List.of("region", "total")));
        assertThrows(RuntimeException.class, () -> grid.addRow(new ArrayList<>(List.of("north"))), "short row");
        try {
            grid.addRow(new ArrayList<>(List.of("north", "12")));
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals("region,total\nnorth,12", grid.csv(), "csv");
    }
}
