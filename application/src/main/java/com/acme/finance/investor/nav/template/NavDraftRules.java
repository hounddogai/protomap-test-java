package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;

public final class NavDraftRules {
    private NavDraftRules() {}

    public static NavDraftValidator defaultNavDraftValidator() {
        return new NavDraftValidator(
                new ArrayList<>(List.of(
                        new NavDraftBatchSizeRangeRule(255, 3600),
                        new NavDraftThresholdRangeRule(8.5, 592.4),
                        new NavDraftCodeLengthRule(1000),
                        new NavDraftCodePrefixRule("OPS"),
                        new NavDraftAllowedLabelRule(new ArrayList<>()))));
    }
}
