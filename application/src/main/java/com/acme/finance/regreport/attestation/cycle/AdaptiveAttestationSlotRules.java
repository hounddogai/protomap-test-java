package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveAttestationSlotRules {
    private AdaptiveAttestationSlotRules() {}

    public static AdaptiveAttestationSlotValidator defaultAdaptiveAttestationSlotValidator() {
        return new AdaptiveAttestationSlotValidator(
                new ArrayList<>(List.of(
                        new AdaptiveAttestationSlotRequiredTitleRule("adaptive attestation slot needs an entry"),
                        new AdaptiveAttestationSlotRequiredCodeRule("adaptive attestation slot needs a value"),
                        new AdaptiveAttestationSlotTitleLengthRule(80),
                        new AdaptiveAttestationSlotRequiredLocaleRule("adaptive attestation slot needs an entry"),
                        new AdaptiveAttestationSlotCeilingRangeRule(6.8, 4336.1),
                        new AdaptiveAttestationSlotAttemptsRangeRule(64, 86400))));
    }
}
