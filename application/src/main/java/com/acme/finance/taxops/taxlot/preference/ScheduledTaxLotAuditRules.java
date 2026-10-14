package com.acme.finance.taxops.taxlot.preference;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledTaxLotAuditRules {
    private ScheduledTaxLotAuditRules() {}

    public static ScheduledTaxLotAuditValidator defaultScheduledTaxLotAuditValidator() {
        return new ScheduledTaxLotAuditValidator(
                new ArrayList<>(List.of(
                        new ScheduledTaxLotAuditThresholdRangeRule(3.5, 1493.5),
                        new ScheduledTaxLotAuditDescriptionLengthRule(86400),
                        new ScheduledTaxLotAuditRequiredTitleRule("scheduled tax lot audit needs this field"),
                        new ScheduledTaxLotAuditRequiredTimezoneRule("scheduled tax lot audit needs a value"),
                        new ScheduledTaxLotAuditRatioRangeRule(8.8, 417.0))));
    }
}
