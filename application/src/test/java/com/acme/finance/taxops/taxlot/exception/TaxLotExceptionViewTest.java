package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotException item = TaxLotExceptions.newTaxLotException("code-287", "name-689");
        TaxLotExceptionView view = TaxLotExceptionViews.toTaxLotExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotExceptionViews.toTaxLotExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
