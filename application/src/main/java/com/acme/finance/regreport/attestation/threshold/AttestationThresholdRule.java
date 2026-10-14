package com.acme.finance.regreport.attestation.threshold;

import java.util.List;

/** A rule a attestation threshold must pass. Check returns its problems, or none. */
public interface AttestationThresholdRule {
    List<String> check(AttestationThreshold item);
}
