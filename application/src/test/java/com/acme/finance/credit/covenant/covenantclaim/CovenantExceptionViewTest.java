package com.acme.finance.credit.covenant.covenantclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantException item = CovenantExceptions.newCovenantException("code-348", "title-474");
        CovenantExceptionView view = CovenantExceptionViews.toCovenantExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantExceptionViews.toCovenantExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
