package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledCreditLineManifestRules {
    private ScheduledCreditLineManifestRules() {}

    public static ScheduledCreditLineManifestValidator defaultScheduledCreditLineManifestValidator() {
        return new ScheduledCreditLineManifestValidator(
                new ArrayList<>(List.of(
                        new ScheduledCreditLineManifestThresholdRangeRule(9.5, 588.2),
                        new ScheduledCreditLineManifestRequiredInvoiceRefRule("scheduled credit line manifest needs this field"),
                        new ScheduledCreditLineManifestAllowedLabelRule(new ArrayList<>(List.of("lenient"))),
                        new ScheduledCreditLineManifestCodeLengthRule(3600),
                        new ScheduledCreditLineManifestLimitRangeRule(16, 255))));
    }
}
