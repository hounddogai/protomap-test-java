package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScenarioAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScenarioAgreement item = ScenarioAgreements.newScenarioAgreement("code-318", "label-253");
        ScenarioAgreementView view = ScenarioAgreementViews.toScenarioAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScenarioAgreementViews.toScenarioAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
