package com.acme.finance.regreport.attestation.window;

import java.util.List;

/** A rule a attestation policy must pass. Check returns its problems, or none. */
public interface AttestationPolicyRule {
    List<String> check(AttestationPolicy item);
}
