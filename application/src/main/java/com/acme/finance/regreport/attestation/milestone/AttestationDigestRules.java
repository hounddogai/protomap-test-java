package com.acme.finance.regreport.attestation.milestone;

import java.util.ArrayList;
import java.util.List;

public final class AttestationDigestRules {
    private AttestationDigestRules() {}

    public static AttestationDigestValidator defaultAttestationDigestValidator() {
        return new AttestationDigestValidator(
                new ArrayList<>(List.of(
                        new AttestationDigestRequiredTitleRule("attestation digest needs a value"),
                        new AttestationDigestRevisionRangeRule(16, 64),
                        new AttestationDigestRequiredExternalRefRule("attestation digest needs this field"),
                        new AttestationDigestTitleLengthRule(64),
                        new AttestationDigestCodePrefixRule("REF"))));
    }
}
