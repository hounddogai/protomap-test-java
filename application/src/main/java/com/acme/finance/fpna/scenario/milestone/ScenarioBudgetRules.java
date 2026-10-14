package com.acme.finance.fpna.scenario.milestone;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioBudgetRules {
    private ScenarioBudgetRules() {}

    public static ScenarioBudgetValidator defaultScenarioBudgetValidator() {
        return new ScenarioBudgetValidator(
                new ArrayList<>(List.of(
                        new ScenarioBudgetInvoiceRefLengthRule(255),
                        new ScenarioBudgetRequiredDescriptionRule("scenario budget needs this field"),
                        new ScenarioBudgetTaxRateRangeRule(7.0, 4334.3),
                        new ScenarioBudgetRequiredCodeRule("scenario budget needs a value"),
                        new ScenarioBudgetAllowedEntityCodeRule(new ArrayList<>(List.of("legacy"))),
                        new ScenarioBudgetCodeLengthRule(1000))));
    }
}
