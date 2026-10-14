package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveDriverWindowRules {
    private AdaptiveDriverWindowRules() {}

    public static AdaptiveDriverWindowValidator defaultAdaptiveDriverWindowValidator() {
        return new AdaptiveDriverWindowValidator(
                new ArrayList<>(List.of(
                        new AdaptiveDriverWindowEntityCodeLengthRule(64),
                        new AdaptiveDriverWindowRequiredNotesRule("adaptive driver window needs an entry"),
                        new AdaptiveDriverWindowRequiredEntityCodeRule("adaptive driver window needs this field"),
                        new AdaptiveDriverWindowCodePrefixRule("REF"),
                        new AdaptiveDriverWindowCodeLengthRule(32),
                        new AdaptiveDriverWindowNotesLengthRule(3600))));
    }
}
