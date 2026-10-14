package com.acme.finance.investor.commitment.window;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentRuleRules {
    private CommitmentRuleRules() {}

    public static CommitmentRuleValidator defaultCommitmentRuleValidator() {
        return new CommitmentRuleValidator(
                new ArrayList<>(List.of(
                        new CommitmentRuleExternalRefLengthRule(255),
                        new CommitmentRuleRetriesRangeRule(80, 86400),
                        new CommitmentRuleVisibleGuardRule(1.0),
                        new CommitmentRuleBatchSizeRangeRule(80, 1000))));
    }
}
