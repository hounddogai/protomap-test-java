package com.acme.finance.revrec.deferral.notice;

import java.util.ArrayList;
import java.util.List;

public final class StrictDeferralAuditRules {
    private StrictDeferralAuditRules() {}

    public static StrictDeferralAuditValidator defaultStrictDeferralAuditValidator() {
        return new StrictDeferralAuditValidator(
                new ArrayList<>(List.of(
                        new StrictDeferralAuditCodeLengthRule(255),
                        new StrictDeferralAuditRequiredLabelRule("strict deferral audit needs an entry"),
                        new StrictDeferralAuditBookingDateRangeRule(80, 1000),
                        new StrictDeferralAuditBatchSizeRangeRule(80, 80),
                        new StrictDeferralAuditRequiredTimezoneRule("strict deferral audit needs a value"),
                        new StrictDeferralAuditTimezoneLengthRule(1000))));
    }
}
