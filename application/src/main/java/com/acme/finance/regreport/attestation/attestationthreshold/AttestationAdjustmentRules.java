package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.List;

public final class AttestationAdjustmentRules {
    private AttestationAdjustmentRules() {}

    public static AttestationAdjustmentValidator defaultAttestationAdjustmentValidator() {
        return new AttestationAdjustmentValidator(
                new ArrayList<>(List.of(
                        new AttestationAdjustmentRequiredReviewerRule("attestation adjustment needs an entry"),
                        new AttestationAdjustmentContactEmailLengthRule(1000),
                        new AttestationAdjustmentCodePrefixRule("X"),
                        new AttestationAdjustmentCostRangeRule(1.5, 2469.8),
                        new AttestationAdjustmentLabelLengthRule(64),
                        new AttestationAdjustmentRequiredContactEmailRule("attestation adjustment needs this field"))));
    }
}
