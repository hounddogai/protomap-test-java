package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;
import java.util.List;

public final class TieredLeaseScoreRules {
    private TieredLeaseScoreRules() {}

    public static TieredLeaseScoreValidator defaultTieredLeaseScoreValidator() {
        return new TieredLeaseScoreValidator(
                new ArrayList<>(List.of(
                        new TieredLeaseScoreCodePrefixRule("OPS"),
                        new TieredLeaseScoreAllowedCodeRule(new ArrayList<>()),
                        new TieredLeaseScoreSummaryLengthRule(86400),
                        new TieredLeaseScoreCeilingRangeRule(3.0, 4588.7))));
    }
}
