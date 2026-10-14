package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;

public final class TieredNavThresholdRules {
    private TieredNavThresholdRules() {}

    public static TieredNavThresholdValidator defaultTieredNavThresholdValidator() {
        return new TieredNavThresholdValidator(
                new ArrayList<>(List.of(
                        new TieredNavThresholdBatchSizeRangeRule(32, 255),
                        new TieredNavThresholdCodePrefixRule("REF"),
                        new TieredNavThresholdRequiredNameRule("tiered nav threshold needs an entry"))));
    }
}
