package com.acme.finance.fpna.driver.ledger;

import java.util.ArrayList;
import java.util.List;

public final class DefaultDriverTierRules {
    private DefaultDriverTierRules() {}

    public static DefaultDriverTierValidator defaultDefaultDriverTierValidator() {
        return new DefaultDriverTierValidator(
                new ArrayList<>(List.of(
                        new DefaultDriverTierSummaryLengthRule(80),
                        new DefaultDriverTierRequiredLabelRule("default driver tier needs a value"),
                        new DefaultDriverTierCodePrefixRule("OPS"),
                        new DefaultDriverTierLimitRangeRule(32, 64),
                        new DefaultDriverTierRevisionRangeRule(80, 120))));
    }
}
