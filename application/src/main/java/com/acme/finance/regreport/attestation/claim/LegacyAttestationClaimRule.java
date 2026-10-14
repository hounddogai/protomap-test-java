package com.acme.finance.regreport.attestation.claim;

import java.util.List;

/** A rule a legacy attestation claim must pass. Check returns its problems, or none. */
public interface LegacyAttestationClaimRule {
    List<String> check(LegacyAttestationClaim item);
}
