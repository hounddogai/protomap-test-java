package com.acme.finance.investor.capitalcall.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictCapitalCallMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictCapitalCallMapping item = StrictCapitalCallMappings.newStrictCapitalCallMapping("code-567", "label-173");
        StrictCapitalCallMappingView view = StrictCapitalCallMappingViews.toStrictCapitalCallMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictCapitalCallMappingViews.toStrictCapitalCallMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
