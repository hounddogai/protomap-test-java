package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitBatchRules {
    private SpendLimitBatchRules() {}

    public static SpendLimitBatchValidator defaultSpendLimitBatchValidator() {
        return new SpendLimitBatchValidator(
                new ArrayList<>(List.of(
                        new SpendLimitBatchTitleLengthRule(16),
                        new SpendLimitBatchChannelLengthRule(1000),
                        new SpendLimitBatchCodePrefixRule("ACM"),
                        new SpendLimitBatchNameLengthRule(86400),
                        new SpendLimitBatchApprovalLimitRangeRule(2.3, 2542.6))));
    }
}
