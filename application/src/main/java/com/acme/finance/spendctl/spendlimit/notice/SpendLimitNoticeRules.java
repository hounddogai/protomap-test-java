package com.acme.finance.spendctl.spendlimit.notice;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitNoticeRules {
    private SpendLimitNoticeRules() {}

    public static SpendLimitNoticeValidator defaultSpendLimitNoticeValidator() {
        return new SpendLimitNoticeValidator(
                new ArrayList<>(List.of(
                        new SpendLimitNoticeAllowedCostCenterRule(new ArrayList<>(List.of("legacy"))),
                        new SpendLimitNoticeWeightRangeRule(9.2, 544.0),
                        new SpendLimitNoticeNameLengthRule(64),
                        new SpendLimitNoticeCodeLengthRule(120))));
    }
}
