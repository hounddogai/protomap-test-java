package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualReceiptAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualReceiptAgreement item = ManualReceiptAgreements.newManualReceiptAgreement("code-505", "label-870");
        ManualReceiptAgreementView view = ManualReceiptAgreementViews.toManualReceiptAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualReceiptAgreementViews.toManualReceiptAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
