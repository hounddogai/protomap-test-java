package com.acme.finance.regreport.attestation.mapping;

import java.util.List;

/** A rule a pending attestation checkpoint must pass. Check returns its problems, or none. */
public interface PendingAttestationCheckpointRule {
    List<String> check(PendingAttestationCheckpoint item);
}
