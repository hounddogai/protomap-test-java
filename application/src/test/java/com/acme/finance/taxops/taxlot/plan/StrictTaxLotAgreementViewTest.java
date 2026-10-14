package com.acme.finance.taxops.taxlot.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictTaxLotAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictTaxLotAgreement item = StrictTaxLotAgreements.newStrictTaxLotAgreement("code-857", "title-917");
        StrictTaxLotAgreementView view = StrictTaxLotAgreementViews.toStrictTaxLotAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictTaxLotAgreementViews.toStrictTaxLotAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
