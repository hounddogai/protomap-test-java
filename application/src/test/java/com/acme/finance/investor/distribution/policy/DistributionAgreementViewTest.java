package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DistributionAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DistributionAgreement item = DistributionAgreements.newDistributionAgreement("code-145", "label-808");
        DistributionAgreementView view = DistributionAgreementViews.toDistributionAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DistributionAgreementViews.toDistributionAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
