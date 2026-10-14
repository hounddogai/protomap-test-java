package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanAgreement item = HeadcountPlanAgreements.newHeadcountPlanAgreement("code-269", "name-424");
        HeadcountPlanAgreementView view = HeadcountPlanAgreementViews.toHeadcountPlanAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanAgreementViews.toHeadcountPlanAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
