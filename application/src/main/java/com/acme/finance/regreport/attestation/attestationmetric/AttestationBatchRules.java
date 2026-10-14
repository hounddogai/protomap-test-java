package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public final class AttestationBatchRules {
    private AttestationBatchRules() {}

    public static AttestationBatchValidator defaultAttestationBatchValidator() {
        return new AttestationBatchValidator(
                new ArrayList<>(List.of(
                        new AttestationBatchPinnedGuardRule(1000),
                        new AttestationBatchFiscalPeriodLengthRule(32),
                        new AttestationBatchAllowedCodeRule(new ArrayList<>(List.of("rolling", "adaptive"))))));
    }
}
