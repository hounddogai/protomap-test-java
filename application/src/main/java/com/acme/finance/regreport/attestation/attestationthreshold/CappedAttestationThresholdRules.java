package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.List;

public final class CappedAttestationThresholdRules {
    private CappedAttestationThresholdRules() {}

    public static CappedAttestationThresholdValidator defaultCappedAttestationThresholdValidator() {
        return new CappedAttestationThresholdValidator(
                new ArrayList<>(List.of(
                        new CappedAttestationThresholdPinnedGuardRule(86400),
                        new CappedAttestationThresholdQuantityRangeRule(1000, 3600),
                        new CappedAttestationThresholdCodePrefixRule("REF"),
                        new CappedAttestationThresholdOwnerIdLengthRule(32),
                        new CappedAttestationThresholdAllowedExternalRefRule(new ArrayList<>()),
                        new CappedAttestationThresholdVersionRangeRule(120, 255))));
    }
}
