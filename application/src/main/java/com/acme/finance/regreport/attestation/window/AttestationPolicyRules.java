package com.acme.finance.regreport.attestation.window;

import java.util.ArrayList;
import java.util.List;

public final class AttestationPolicyRules {
    private AttestationPolicyRules() {}

    public static AttestationPolicyValidator defaultAttestationPolicyValidator() {
        return new AttestationPolicyValidator(
                new ArrayList<>(List.of(
                        new AttestationPolicyRequiredSummaryRule("attestation policy needs a value"),
                        new AttestationPolicyCostCenterLengthRule(3600),
                        new AttestationPolicyRequiredCodeRule("attestation policy needs this field"))));
    }
}
