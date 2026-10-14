package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalVarianceAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalVarianceAgreement item = RegionalVarianceAgreements.newRegionalVarianceAgreement("code-13", "title-46");
        RegionalVarianceAgreementView view = RegionalVarianceAgreementViews.toRegionalVarianceAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalVarianceAgreementViews.toRegionalVarianceAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
