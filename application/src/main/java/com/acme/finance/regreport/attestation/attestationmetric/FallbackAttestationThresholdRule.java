package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.List;

/** A rule a fallback attestation threshold must pass. Check returns its problems, or none. */
public interface FallbackAttestationThresholdRule {
    List<String> check(FallbackAttestationThreshold item);
}
