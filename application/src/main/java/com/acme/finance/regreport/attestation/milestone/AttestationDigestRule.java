package com.acme.finance.regreport.attestation.milestone;

import java.util.List;

/** A rule a attestation digest must pass. Check returns its problems, or none. */
public interface AttestationDigestRule {
    List<String> check(AttestationDigest item);
}
