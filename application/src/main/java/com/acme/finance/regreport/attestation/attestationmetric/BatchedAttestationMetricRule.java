package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.List;

/** A rule a batched attestation metric must pass. Check returns its problems, or none. */
public interface BatchedAttestationMetricRule {
    List<String> check(BatchedAttestationMetric item);
}
