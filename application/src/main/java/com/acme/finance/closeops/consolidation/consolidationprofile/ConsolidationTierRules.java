package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationTierRules {
    private ConsolidationTierRules() {}

    public static ConsolidationTierValidator defaultConsolidationTierValidator() {
        return new ConsolidationTierValidator(
                new ArrayList<>(List.of(
                        new ConsolidationTierUnitLengthRule(86400),
                        new ConsolidationTierRetriesRangeRule(32, 64),
                        new ConsolidationTierRequiredNameRule("consolidation tier needs a value"),
                        new ConsolidationTierMarginRangeRule(8.4, 1346.6))));
    }
}
