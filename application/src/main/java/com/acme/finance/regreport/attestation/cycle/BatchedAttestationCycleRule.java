package com.acme.finance.regreport.attestation.cycle;

import java.util.List;

/** A rule a batched attestation cycle must pass. Check returns its problems, or none. */
public interface BatchedAttestationCycleRule {
    List<String> check(BatchedAttestationCycle item);
}
