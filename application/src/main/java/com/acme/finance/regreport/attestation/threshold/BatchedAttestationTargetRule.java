package com.acme.finance.regreport.attestation.threshold;

import java.util.List;

/** A rule a batched attestation target must pass. Check returns its problems, or none. */
public interface BatchedAttestationTargetRule {
    List<String> check(BatchedAttestationTarget item);
}
