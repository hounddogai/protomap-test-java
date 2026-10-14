package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryCommitmentRuleRules {
    private PrimaryCommitmentRuleRules() {}

    public static PrimaryCommitmentRuleValidator defaultPrimaryCommitmentRuleValidator() {
        return new PrimaryCommitmentRuleValidator(
                new ArrayList<>(List.of(
                        new PrimaryCommitmentRuleApprovedGuardRule(3600),
                        new PrimaryCommitmentRuleRetriesRangeRule(120, 255),
                        new PrimaryCommitmentRuleCodeLengthRule(3600),
                        new PrimaryCommitmentRuleRequiredTitleRule("primary commitment rule needs this field"))));
    }
}
