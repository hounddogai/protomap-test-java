package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryConsolidationAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryConsolidationAgreement item = PrimaryConsolidationAgreements.newPrimaryConsolidationAgreement("code-811", "title-164");
        PrimaryConsolidationAgreementView view = PrimaryConsolidationAgreementViews.toPrimaryConsolidationAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryConsolidationAgreementViews.toPrimaryConsolidationAgreementViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
