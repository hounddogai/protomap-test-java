package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.List;

/** A rule a adaptive attestation digest must pass. Check returns its problems, or none. */
public interface AdaptiveAttestationDigestRule {
    List<String> check(AdaptiveAttestationDigest item);
}
