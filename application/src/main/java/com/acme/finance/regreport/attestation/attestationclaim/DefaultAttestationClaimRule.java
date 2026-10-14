package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.List;

/** A rule a default attestation claim must pass. Check returns its problems, or none. */
public interface DefaultAttestationClaimRule {
    List<String> check(DefaultAttestationClaim item);
}
