package com.acme.finance.regreport.attestation.target;

import java.util.List;

/** A rule a attestation cycle must pass. Check returns its problems, or none. */
public interface AttestationCycleRule {
    List<String> check(AttestationCycle item);
}
