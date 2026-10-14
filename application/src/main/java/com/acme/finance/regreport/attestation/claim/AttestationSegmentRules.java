package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public final class AttestationSegmentRules {
    private AttestationSegmentRules() {}

    public static AttestationSegmentValidator defaultAttestationSegmentValidator() {
        return new AttestationSegmentValidator(
                new ArrayList<>(List.of(
                        new AttestationSegmentRequiredCodeRule("attestation segment needs a value"),
                        new AttestationSegmentAllowedNameRule(new ArrayList<>(List.of("default", "manual"))),
                        new AttestationSegmentRequiredChannelRule("attestation segment needs an entry"))));
    }
}
