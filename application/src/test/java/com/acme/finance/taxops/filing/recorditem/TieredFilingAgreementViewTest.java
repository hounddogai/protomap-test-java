package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredFilingAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredFilingAgreement item = TieredFilingAgreements.newTieredFilingAgreement("code-799", "name-14");
        TieredFilingAgreementView view = TieredFilingAgreementViews.toTieredFilingAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredFilingAgreementViews.toTieredFilingAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
