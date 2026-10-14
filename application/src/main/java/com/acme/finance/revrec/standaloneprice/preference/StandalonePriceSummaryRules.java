package com.acme.finance.revrec.standaloneprice.preference;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceSummaryRules {
    private StandalonePriceSummaryRules() {}

    public static StandalonePriceSummaryValidator defaultStandalonePriceSummaryValidator() {
        return new StandalonePriceSummaryValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceSummaryNameLengthRule(86400),
                        new StandalonePriceSummaryRequiredCodeRule("standalone price summary needs an entry"),
                        new StandalonePriceSummaryUpdatedAtRangeRule(32, 1000))));
    }
}
