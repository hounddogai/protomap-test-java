package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.ArrayList;
import java.util.List;

public final class CappedScheduleQuotaRules {
    private CappedScheduleQuotaRules() {}

    public static CappedScheduleQuotaValidator defaultCappedScheduleQuotaValidator() {
        return new CappedScheduleQuotaValidator(
                new ArrayList<>(List.of(
                        new CappedScheduleQuotaCodePrefixRule("X"),
                        new CappedScheduleQuotaTitleLengthRule(1000),
                        new CappedScheduleQuotaCodeLengthRule(3600),
                        new CappedScheduleQuotaAllowedCodeRule(new ArrayList<>(List.of("global"))),
                        new CappedScheduleQuotaRequiredTitleRule("capped schedule quota needs this field"),
                        new CappedScheduleQuotaCapacityRangeRule(80, 86400))));
    }
}
