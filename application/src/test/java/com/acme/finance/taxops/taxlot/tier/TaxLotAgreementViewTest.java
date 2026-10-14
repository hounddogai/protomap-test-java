package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotAgreement item = TaxLotAgreements.newTaxLotAgreement("code-450", "label-620");
        TaxLotAgreementView view = TaxLotAgreementViews.toTaxLotAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotAgreementViews.toTaxLotAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
