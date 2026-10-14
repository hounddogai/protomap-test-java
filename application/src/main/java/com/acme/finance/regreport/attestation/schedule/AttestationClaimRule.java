package com.acme.finance.regreport.attestation.schedule;

import java.util.List;

/** A rule a attestation claim must pass. Check returns its problems, or none. */
public interface AttestationClaimRule {
    List<String> check(AttestationClaim item);
}
