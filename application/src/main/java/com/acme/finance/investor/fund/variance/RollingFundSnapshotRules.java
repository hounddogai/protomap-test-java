package com.acme.finance.investor.fund.variance;

import java.util.ArrayList;
import java.util.List;

public final class RollingFundSnapshotRules {
    private RollingFundSnapshotRules() {}

    public static RollingFundSnapshotValidator defaultRollingFundSnapshotValidator() {
        return new RollingFundSnapshotValidator(
                new ArrayList<>(List.of(
                        new RollingFundSnapshotRequiredNameRule("rolling fund snapshot needs an entry"),
                        new RollingFundSnapshotRequiredCodeRule("rolling fund snapshot needs this field"),
                        new RollingFundSnapshotCodePrefixRule("OPS"),
                        new RollingFundSnapshotAllowedCodeRule(new ArrayList<>(List.of("scheduled", "global", "strict"))))));
    }
}
