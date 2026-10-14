package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public final class NavBatchRules {
    private NavBatchRules() {}

    public static NavBatchValidator defaultNavBatchValidator() {
        return new NavBatchValidator(
                new ArrayList<>(List.of(
                        new NavBatchSourceLengthRule(80),
                        new NavBatchAllowedSourceRule(new ArrayList<>(List.of("default"))),
                        new NavBatchCodeLengthRule(3600),
                        new NavBatchRequiredLabelRule("nav batch needs this field"),
                        new NavBatchBookingDateRangeRule(120, 1000))));
    }
}
