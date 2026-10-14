package com.acme.finance.regreport.attestation.metric;

import java.util.List;

/** A rule a strict attestation claim must pass. Check returns its problems, or none. */
public interface StrictAttestationClaimRule {
    List<String> check(StrictAttestationClaim item);
}
