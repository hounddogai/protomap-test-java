package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientAmortizationLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientAmortizationLedger item = LenientAmortizationLedgers.newLenientAmortizationLedger("code-517", "label-230");
        LenientAmortizationLedgerView view = LenientAmortizationLedgerViews.toLenientAmortizationLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientAmortizationLedgerViews.toLenientAmortizationLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
