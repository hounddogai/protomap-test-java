package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;
import java.util.List;

public final class BatchedAttestationTargetRules {
    private BatchedAttestationTargetRules() {}

    public static BatchedAttestationTargetValidator defaultBatchedAttestationTargetValidator() {
        return new BatchedAttestationTargetValidator(
                new ArrayList<>(List.of(
                        new BatchedAttestationTargetNameLengthRule(3600),
                        new BatchedAttestationTargetRequiredNameRule("batched attestation target needs a value"),
                        new BatchedAttestationTargetRequiredCodeRule("batched attestation target needs a value"),
                        new BatchedAttestationTargetLabelLengthRule(86400),
                        new BatchedAttestationTargetVersionRangeRule(80, 3600),
                        new BatchedAttestationTargetRequiredLabelRule("batched attestation target needs an entry"))));
    }
}
