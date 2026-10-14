package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalAgreement item = RenewalAgreements.newRenewalAgreement("code-445", "name-880");
        RenewalAgreementView view = RenewalAgreementViews.toRenewalAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalAgreementViews.toRenewalAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
