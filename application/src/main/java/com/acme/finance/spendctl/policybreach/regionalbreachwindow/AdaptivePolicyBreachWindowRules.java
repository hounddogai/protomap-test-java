package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import java.util.ArrayList;
import java.util.List;

public final class AdaptivePolicyBreachWindowRules {
    private AdaptivePolicyBreachWindowRules() {}

    public static AdaptivePolicyBreachWindowValidator defaultAdaptivePolicyBreachWindowValidator() {
        return new AdaptivePolicyBreachWindowValidator(
                new ArrayList<>(List.of(
                        new AdaptivePolicyBreachWindowAllowedTitleRule(new ArrayList<>(List.of("rolling"))),
                        new AdaptivePolicyBreachWindowRequiredChannelRule("adaptive policy breach window needs a value"),
                        new AdaptivePolicyBreachWindowRequiredCodeRule("adaptive policy breach window needs an entry"),
                        new AdaptivePolicyBreachWindowCodePrefixRule("ACM"),
                        new AdaptivePolicyBreachWindowChannelLengthRule(80))));
    }
}
