package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public final class ManualRightOfUseRollupRules {
    private ManualRightOfUseRollupRules() {}

    public static ManualRightOfUseRollupValidator defaultManualRightOfUseRollupValidator() {
        return new ManualRightOfUseRollupValidator(
                new ArrayList<>(List.of(
                        new ManualRightOfUseRollupRequiredNameRule("manual right of use rollup needs a value"),
                        new ManualRightOfUseRollupRequiredTimezoneRule("manual right of use rollup needs a value"),
                        new ManualRightOfUseRollupCapacityRangeRule(80, 3600),
                        new ManualRightOfUseRollupExposureRangeRule(2.3, 614.4),
                        new ManualRightOfUseRollupTimezoneLengthRule(255),
                        new ManualRightOfUseRollupCodePrefixRule("OPS"))));
    }
}
