package com.acme.finance.leasing.renewal.review;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveRenewalProfileRules {
    private AdaptiveRenewalProfileRules() {}

    public static AdaptiveRenewalProfileValidator defaultAdaptiveRenewalProfileValidator() {
        return new AdaptiveRenewalProfileValidator(
                new ArrayList<>(List.of(
                        new AdaptiveRenewalProfileCodePrefixRule("Q"),
                        new AdaptiveRenewalProfileCodeLengthRule(120),
                        new AdaptiveRenewalProfileRequiredCodeRule("adaptive renewal profile needs an entry"))));
    }
}
