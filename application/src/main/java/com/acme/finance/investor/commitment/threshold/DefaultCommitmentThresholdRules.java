package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;

public final class DefaultCommitmentThresholdRules {
    private DefaultCommitmentThresholdRules() {}

    public static DefaultCommitmentThresholdValidator defaultDefaultCommitmentThresholdValidator() {
        return new DefaultCommitmentThresholdValidator(
                new ArrayList<>(List.of(
                        new DefaultCommitmentThresholdAllowedTitleRule(new ArrayList<>(List.of("pending", "primary"))),
                        new DefaultCommitmentThresholdCodeLengthRule(80),
                        new DefaultCommitmentThresholdRequiredCodeRule("default commitment threshold needs a value"),
                        new DefaultCommitmentThresholdTitleLengthRule(86400),
                        new DefaultCommitmentThresholdCodePrefixRule("REF"))));
    }
}
