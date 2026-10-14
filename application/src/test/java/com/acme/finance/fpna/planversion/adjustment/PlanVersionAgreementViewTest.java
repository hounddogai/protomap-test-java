package com.acme.finance.fpna.planversion.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PlanVersionAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PlanVersionAgreement item = PlanVersionAgreements.newPlanVersionAgreement("code-552", "title-986");
        PlanVersionAgreementView view = PlanVersionAgreementViews.toPlanVersionAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PlanVersionAgreementViews.toPlanVersionAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
