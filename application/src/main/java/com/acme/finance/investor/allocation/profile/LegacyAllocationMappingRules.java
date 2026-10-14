package com.acme.finance.investor.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public final class LegacyAllocationMappingRules {
    private LegacyAllocationMappingRules() {}

    public static LegacyAllocationMappingValidator defaultLegacyAllocationMappingValidator() {
        return new LegacyAllocationMappingValidator(
                new ArrayList<>(List.of(
                        new LegacyAllocationMappingGlAccountLengthRule(80),
                        new LegacyAllocationMappingBatchSizeRangeRule(120, 3600),
                        new LegacyAllocationMappingRequiredTitleRule("legacy allocation mapping needs a value"),
                        new LegacyAllocationMappingTimezoneLengthRule(1000),
                        new LegacyAllocationMappingArchivedGuardRule(3600))));
    }
}
