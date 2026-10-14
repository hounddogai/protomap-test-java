package com.acme.finance.regreport.attestation.target;

import java.util.ArrayList;
import java.util.List;

public final class GlobalAttestationTargetRules {
    private GlobalAttestationTargetRules() {}

    public static GlobalAttestationTargetValidator defaultGlobalAttestationTargetValidator() {
        return new GlobalAttestationTargetValidator(
                new ArrayList<>(List.of(
                        new GlobalAttestationTargetChannelLengthRule(16),
                        new GlobalAttestationTargetAllowedContactEmailRule(new ArrayList<>(List.of("legacy", "scheduled"))),
                        new GlobalAttestationTargetNameLengthRule(3600),
                        new GlobalAttestationTargetRequiredChannelRule("global attestation target needs this field"),
                        new GlobalAttestationTargetRequiredNameRule("global attestation target needs an entry"),
                        new GlobalAttestationTargetGraceDaysRangeRule(64, 64))));
    }
}
