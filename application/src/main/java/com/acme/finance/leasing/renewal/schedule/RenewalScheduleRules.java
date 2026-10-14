package com.acme.finance.leasing.renewal.schedule;

import java.util.ArrayList;
import java.util.List;

public final class RenewalScheduleRules {
    private RenewalScheduleRules() {}

    public static RenewalScheduleValidator defaultRenewalScheduleValidator() {
        return new RenewalScheduleValidator(
                new ArrayList<>(List.of(
                        new RenewalScheduleInvoiceRefLengthRule(3600),
                        new RenewalScheduleSummaryLengthRule(80),
                        new RenewalScheduleRequiredSummaryRule("renewal schedule needs this field"))));
    }
}
