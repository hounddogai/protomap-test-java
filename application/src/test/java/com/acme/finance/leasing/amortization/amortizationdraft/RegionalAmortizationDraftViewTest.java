package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalAmortizationDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalAmortizationDraft item = RegionalAmortizationDrafts.newRegionalAmortizationDraft("code-805", "title-81");
        RegionalAmortizationDraftView view = RegionalAmortizationDraftViews.toRegionalAmortizationDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalAmortizationDraftViews.toRegionalAmortizationDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
