package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictEliminationExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictEliminationException item = StrictEliminationExceptions.newStrictEliminationException("code-284", "name-503");
        StrictEliminationExceptionView view = StrictEliminationExceptionViews.toStrictEliminationExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictEliminationExceptionViews.toStrictEliminationExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
