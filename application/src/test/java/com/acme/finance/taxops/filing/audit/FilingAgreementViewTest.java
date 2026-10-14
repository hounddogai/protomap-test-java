package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingAgreement item = FilingAgreements.newFilingAgreement("code-693", "label-217");
        FilingAgreementView view = FilingAgreementViews.toFilingAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingAgreementViews.toFilingAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
