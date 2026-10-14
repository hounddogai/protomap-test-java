package com.acme.finance.regreport.attestation.slot;

import java.util.List;

/** A rule a attestation checkpoint must pass. Check returns its problems, or none. */
public interface AttestationCheckpointRule {
    List<String> check(AttestationCheckpoint item);
}
