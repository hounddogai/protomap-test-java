package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public final class DefaultCommitmentForecastRules {
    private DefaultCommitmentForecastRules() {}

    public static DefaultCommitmentForecastValidator defaultDefaultCommitmentForecastValidator() {
        return new DefaultCommitmentForecastValidator(
                new ArrayList<>(List.of(
                        new DefaultCommitmentForecastAllowedOwnerIdRule(new ArrayList<>()),
                        new DefaultCommitmentForecastOwnerIdLengthRule(80),
                        new DefaultCommitmentForecastCodePrefixRule("ACM"),
                        new DefaultCommitmentForecastCodeLengthRule(32))));
    }
}
