package com.acme.finance.regreport.attestation.mapping;

import java.util.List;

/** A rule a adaptive attestation policy must pass. Check returns its problems, or none. */
public interface AdaptiveAttestationPolicyRule {
    List<String> check(AdaptiveAttestationPolicy item);
}
