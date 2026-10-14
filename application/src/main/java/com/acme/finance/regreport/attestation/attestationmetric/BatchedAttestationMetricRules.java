package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public final class BatchedAttestationMetricRules {
    private BatchedAttestationMetricRules() {}

    public static BatchedAttestationMetricValidator defaultBatchedAttestationMetricValidator() {
        return new BatchedAttestationMetricValidator(
                new ArrayList<>(List.of(
                        new BatchedAttestationMetricRequiredLabelRule("batched attestation metric needs a value"),
                        new BatchedAttestationMetricFiscalPeriodLengthRule(86400),
                        new BatchedAttestationMetricInterestRateRangeRule(9.1, 4660.9),
                        new BatchedAttestationMetricLabelLengthRule(32))));
    }
}
