package com.acme.finance.fpna.driver.forecast;

import java.util.ArrayList;
import java.util.List;

public final class StrictDriverTierRules {
    private StrictDriverTierRules() {}

    public static StrictDriverTierValidator defaultStrictDriverTierValidator() {
        return new StrictDriverTierValidator(
                new ArrayList<>(List.of(
                        new StrictDriverTierRequiredLocaleRule("strict driver tier needs a value"),
                        new StrictDriverTierRequiredNameRule("strict driver tier needs an entry"),
                        new StrictDriverTierCodePrefixRule("REF"),
                        new StrictDriverTierRequiredChannelRule("strict driver tier needs a value"))));
    }
}
