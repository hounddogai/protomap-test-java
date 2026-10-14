package com.acme.finance.regreport.attestation.tier;

import java.util.List;

/** A rule a attestation request must pass. Check returns its problems, or none. */
public interface AttestationRequestRule {
    List<String> check(AttestationRequest item);
}
