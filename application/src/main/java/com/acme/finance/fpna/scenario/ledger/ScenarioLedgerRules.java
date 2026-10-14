package com.acme.finance.fpna.scenario.ledger;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioLedgerRules {
    private ScenarioLedgerRules() {}

    public static ScenarioLedgerValidator defaultScenarioLedgerValidator() {
        return new ScenarioLedgerValidator(
                new ArrayList<>(List.of(
                        new ScenarioLedgerBookingDateRangeRule(255, 1000),
                        new ScenarioLedgerCostCenterLengthRule(86400),
                        new ScenarioLedgerRequiredTitleRule("scenario ledger needs a value"))));
    }
}
