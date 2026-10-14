package com.acme.finance.credit.rating.metric;

import java.util.ArrayList;
import java.util.List;

public final class PendingRatingMetricRules {
    private PendingRatingMetricRules() {}

    public static PendingRatingMetricValidator defaultPendingRatingMetricValidator() {
        return new PendingRatingMetricValidator(
                new ArrayList<>(List.of(
                        new PendingRatingMetricRequiredInvoiceRefRule("pending rating metric needs an entry"),
                        new PendingRatingMetricAllowedNameRule(new ArrayList<>(List.of("manual", "scheduled"))),
                        new PendingRatingMetricCodePrefixRule("X"),
                        new PendingRatingMetricCodeLengthRule(120))));
    }
}
