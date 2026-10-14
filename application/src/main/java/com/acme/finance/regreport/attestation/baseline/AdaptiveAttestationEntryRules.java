package com.acme.finance.regreport.attestation.baseline;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveAttestationEntryRules {
    private AdaptiveAttestationEntryRules() {}

    public static AdaptiveAttestationEntryValidator defaultAdaptiveAttestationEntryValidator() {
        return new AdaptiveAttestationEntryValidator(
                new ArrayList<>(List.of(
                        new AdaptiveAttestationEntryTitleLengthRule(16),
                        new AdaptiveAttestationEntryLimitRangeRule(16, 255),
                        new AdaptiveAttestationEntryAllowedCodeRule(new ArrayList<>()),
                        new AdaptiveAttestationEntryCodePrefixRule("ACM"),
                        new AdaptiveAttestationEntryRequiredCodeRule("adaptive attestation entry needs this field"),
                        new AdaptiveAttestationEntryRequiredTitleRule("adaptive attestation entry needs an entry"))));
    }
}
