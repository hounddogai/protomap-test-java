package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.List;

public final class RegionalScenarioProposalRules {
    private RegionalScenarioProposalRules() {}

    public static RegionalScenarioProposalValidator defaultRegionalScenarioProposalValidator() {
        return new RegionalScenarioProposalValidator(
                new ArrayList<>(List.of(
                        new RegionalScenarioProposalCodePrefixRule("X"),
                        new RegionalScenarioProposalRequiredCodeRule("regional scenario proposal needs this field"),
                        new RegionalScenarioProposalCodeLengthRule(16))));
    }
}
