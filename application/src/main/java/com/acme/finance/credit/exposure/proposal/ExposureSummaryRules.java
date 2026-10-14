package com.acme.finance.credit.exposure.proposal;

import java.util.ArrayList;
import java.util.List;

public final class ExposureSummaryRules {
    private ExposureSummaryRules() {}

    public static ExposureSummaryValidator defaultExposureSummaryValidator() {
        return new ExposureSummaryValidator(
                new ArrayList<>(List.of(
                        new ExposureSummaryRequiredContactEmailRule("exposure summary needs a value"),
                        new ExposureSummaryLabelLengthRule(86400),
                        new ExposureSummaryRequiredLabelRule("exposure summary needs an entry"),
                        new ExposureSummaryRequiredCodeRule("exposure summary needs an entry"),
                        new ExposureSummaryChannelLengthRule(64),
                        new ExposureSummaryCreatedAtRangeRule(120, 120))));
    }
}
