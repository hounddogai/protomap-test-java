package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalRightOfUseAuditRules {
    private SeasonalRightOfUseAuditRules() {}

    public static SeasonalRightOfUseAuditValidator defaultSeasonalRightOfUseAuditValidator() {
        return new SeasonalRightOfUseAuditValidator(
                new ArrayList<>(List.of(
                        new SeasonalRightOfUseAuditLabelLengthRule(80),
                        new SeasonalRightOfUseAuditCodeLengthRule(120),
                        new SeasonalRightOfUseAuditWeightRangeRule(7.6, 3119.6),
                        new SeasonalRightOfUseAuditGlAccountLengthRule(80))));
    }
}
