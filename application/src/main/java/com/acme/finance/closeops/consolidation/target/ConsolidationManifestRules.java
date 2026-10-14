package com.acme.finance.closeops.consolidation.target;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationManifestRules {
    private ConsolidationManifestRules() {}

    public static ConsolidationManifestValidator defaultConsolidationManifestValidator() {
        return new ConsolidationManifestValidator(
                new ArrayList<>(List.of(
                        new ConsolidationManifestAllowedSegmentRule(new ArrayList<>(List.of("regional"))),
                        new ConsolidationManifestCodeLengthRule(16),
                        new ConsolidationManifestRequiredCodeRule("consolidation manifest needs an entry"),
                        new ConsolidationManifestMaximumRangeRule(5.5, 2298.5),
                        new ConsolidationManifestSegmentLengthRule(16),
                        new ConsolidationManifestTenorDaysRangeRule(3600, 86400))));
    }
}
