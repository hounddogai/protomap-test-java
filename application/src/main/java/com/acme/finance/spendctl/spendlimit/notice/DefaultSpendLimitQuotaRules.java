package com.acme.finance.spendctl.spendlimit.notice;

import java.util.ArrayList;
import java.util.List;

public final class DefaultSpendLimitQuotaRules {
    private DefaultSpendLimitQuotaRules() {}

    public static DefaultSpendLimitQuotaValidator defaultDefaultSpendLimitQuotaValidator() {
        return new DefaultSpendLimitQuotaValidator(
                new ArrayList<>(List.of(
                        new DefaultSpendLimitQuotaApprovalLimitRangeRule(6.9, 4536.1),
                        new DefaultSpendLimitQuotaRequiredCodeRule("default spend limit quota needs an entry"),
                        new DefaultSpendLimitQuotaRequiredLocaleRule("default spend limit quota needs this field"))));
    }
}
