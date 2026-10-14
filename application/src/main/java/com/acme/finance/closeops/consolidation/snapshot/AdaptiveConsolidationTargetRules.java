package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveConsolidationTargetRules {
    private AdaptiveConsolidationTargetRules() {}

    public static AdaptiveConsolidationTargetValidator defaultAdaptiveConsolidationTargetValidator() {
        return new AdaptiveConsolidationTargetValidator(
                new ArrayList<>(List.of(
                        new AdaptiveConsolidationTargetFloorValueRangeRule(2.3, 1821.1),
                        new AdaptiveConsolidationTargetAllowedChannelRule(new ArrayList<>(List.of("fallback"))),
                        new AdaptiveConsolidationTargetCodePrefixRule("OPS"),
                        new AdaptiveConsolidationTargetRequiredCodeRule("adaptive consolidation target needs this field"),
                        new AdaptiveConsolidationTargetChannelLengthRule(3600),
                        new AdaptiveConsolidationTargetCodeLengthRule(80))));
    }
}
