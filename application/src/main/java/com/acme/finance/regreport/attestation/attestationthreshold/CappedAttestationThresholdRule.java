package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.List;

/** A rule a capped attestation threshold must pass. Check returns its problems, or none. */
public interface CappedAttestationThresholdRule {
    List<String> check(CappedAttestationThreshold item);
}
