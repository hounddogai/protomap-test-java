package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DeferralAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DeferralAgreement item = DeferralAgreements.newDeferralAgreement("code-439", "name-491");
        DeferralAgreementView view = DeferralAgreementViews.toDeferralAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DeferralAgreementViews.toDeferralAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
