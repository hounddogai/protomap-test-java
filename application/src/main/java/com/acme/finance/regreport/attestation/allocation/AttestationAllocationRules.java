package com.acme.finance.regreport.attestation.allocation;

import java.util.ArrayList;
import java.util.List;

public final class AttestationAllocationRules {
    private AttestationAllocationRules() {}

    public static AttestationAllocationValidator defaultAttestationAllocationValidator() {
        return new AttestationAllocationValidator(
                new ArrayList<>(List.of(
                        new AttestationAllocationRegionLengthRule(16),
                        new AttestationAllocationAmountRangeRule(7.2, 185.7),
                        new AttestationAllocationRequiredRegionRule("attestation allocation needs a value"),
                        new AttestationAllocationMaximumRangeRule(0.2, 3286.1),
                        new AttestationAllocationRequiredSegmentRule("attestation allocation needs this field"))));
    }
}
