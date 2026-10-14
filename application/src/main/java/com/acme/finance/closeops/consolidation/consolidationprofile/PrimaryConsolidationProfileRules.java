package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryConsolidationProfileRules {
    private PrimaryConsolidationProfileRules() {}

    public static PrimaryConsolidationProfileValidator defaultPrimaryConsolidationProfileValidator() {
        return new PrimaryConsolidationProfileValidator(
                new ArrayList<>(List.of(
                        new PrimaryConsolidationProfileMinimumRangeRule(0.4, 3975.7),
                        new PrimaryConsolidationProfileCountryLengthRule(16),
                        new PrimaryConsolidationProfileRequiredCountryRule("primary consolidation profile needs an entry"),
                        new PrimaryConsolidationProfileTitleLengthRule(3600),
                        new PrimaryConsolidationProfileFloorValueRangeRule(9.6, 3863.5))));
    }
}
