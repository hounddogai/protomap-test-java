package com.acme.finance.regreport.attestation.claim;

import java.util.List;

/** A rule a strict attestation request must pass. Check returns its problems, or none. */
public interface StrictAttestationRequestRule {
    List<String> check(StrictAttestationRequest item);
}
