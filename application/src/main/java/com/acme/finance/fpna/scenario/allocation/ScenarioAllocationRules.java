package com.acme.finance.fpna.scenario.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioAllocationRules {
    private ScenarioAllocationRules() {}

    public static ScenarioAllocationValidator defaultScenarioAllocationValidator() {
        return new ScenarioAllocationValidator(
                new ArrayList<>(List.of(
                        new ScenarioAllocationCodePrefixRule("ACM"),
                        new ScenarioAllocationWindowDaysRangeRule(120, 120),
                        new ScenarioAllocationRequiredInvoiceRefRule("scenario allocation needs a value"),
                        new ScenarioAllocationCodeLengthRule(16))));
    }
}
