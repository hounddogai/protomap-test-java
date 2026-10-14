package com.acme.finance.fpna.variance.notice;

import java.util.ArrayList;
import java.util.List;

public final class DefaultVarianceEntryRules {
    private DefaultVarianceEntryRules() {}

    public static DefaultVarianceEntryValidator defaultDefaultVarianceEntryValidator() {
        return new DefaultVarianceEntryValidator(
                new ArrayList<>(List.of(
                        new DefaultVarianceEntryPhoneLengthRule(64),
                        new DefaultVarianceEntryRequiredTitleRule("default variance entry needs an entry"),
                        new DefaultVarianceEntryRequiredCodeRule("default variance entry needs an entry"),
                        new DefaultVarianceEntryRequiredPhoneRule("default variance entry needs this field"),
                        new DefaultVarianceEntryCodePrefixRule("Q"),
                        new DefaultVarianceEntryFloorValueRangeRule(2.3, 390.0))));
    }
}
