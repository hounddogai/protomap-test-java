package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.List;

public final class BatchedAttestationCycleRules {
    private BatchedAttestationCycleRules() {}

    public static BatchedAttestationCycleValidator defaultBatchedAttestationCycleValidator() {
        return new BatchedAttestationCycleValidator(
                new ArrayList<>(List.of(
                        new BatchedAttestationCycleLabelLengthRule(64),
                        new BatchedAttestationCycleUnitLengthRule(64),
                        new BatchedAttestationCycleThresholdRangeRule(5.1, 2300.5),
                        new BatchedAttestationCycleRequiredLabelRule("batched attestation cycle needs this field"),
                        new BatchedAttestationCycleChannelLengthRule(86400))));
    }
}
