package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.List;

public final class LegacyFilingThresholdRules {
    private LegacyFilingThresholdRules() {}

    public static LegacyFilingThresholdValidator defaultLegacyFilingThresholdValidator() {
        return new LegacyFilingThresholdValidator(
                new ArrayList<>(List.of(
                        new LegacyFilingThresholdFloorValueRangeRule(6.3, 1702.4),
                        new LegacyFilingThresholdQuantityRangeRule(3600, 3600),
                        new LegacyFilingThresholdCountryLengthRule(32),
                        new LegacyFilingThresholdRequiredCodeRule("legacy filing threshold needs an entry"),
                        new LegacyFilingThresholdCodeLengthRule(1000))));
    }
}
