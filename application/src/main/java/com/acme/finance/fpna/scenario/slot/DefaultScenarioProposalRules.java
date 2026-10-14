package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.List;

public final class DefaultScenarioProposalRules {
    private DefaultScenarioProposalRules() {}

    public static DefaultScenarioProposalValidator defaultDefaultScenarioProposalValidator() {
        return new DefaultScenarioProposalValidator(
                new ArrayList<>(List.of(
                        new DefaultScenarioProposalCreatedAtRangeRule(80, 1000),
                        new DefaultScenarioProposalContactEmailLengthRule(86400),
                        new DefaultScenarioProposalAllowedTitleRule(new ArrayList<>(List.of("scheduled"))),
                        new DefaultScenarioProposalCodePrefixRule("ACM"))));
    }
}
