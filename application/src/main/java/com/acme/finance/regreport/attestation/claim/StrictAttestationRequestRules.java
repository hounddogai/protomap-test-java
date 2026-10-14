package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public final class StrictAttestationRequestRules {
    private StrictAttestationRequestRules() {}

    public static StrictAttestationRequestValidator defaultStrictAttestationRequestValidator() {
        return new StrictAttestationRequestValidator(
                new ArrayList<>(List.of(
                        new StrictAttestationRequestCeilingRangeRule(8.8, 4557.6),
                        new StrictAttestationRequestRequiredLabelRule("strict attestation request needs a value"),
                        new StrictAttestationRequestRequiredCountryRule("strict attestation request needs this field"),
                        new StrictAttestationRequestLabelLengthRule(3600),
                        new StrictAttestationRequestCodePrefixRule("X"),
                        new StrictAttestationRequestFloorValueRangeRule(6.7, 2616.8))));
    }
}
