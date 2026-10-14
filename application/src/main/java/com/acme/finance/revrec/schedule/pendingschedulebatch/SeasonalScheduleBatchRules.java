package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalScheduleBatchRules {
    private SeasonalScheduleBatchRules() {}

    public static SeasonalScheduleBatchValidator defaultSeasonalScheduleBatchValidator() {
        return new SeasonalScheduleBatchValidator(
                new ArrayList<>(List.of(
                        new SeasonalScheduleBatchRequiredReviewerRule("seasonal schedule batch needs this field"),
                        new SeasonalScheduleBatchCodePrefixRule("OPS"),
                        new SeasonalScheduleBatchAllowedInvoiceRefRule(new ArrayList<>(List.of("seasonal"))))));
    }
}
