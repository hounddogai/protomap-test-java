package com.acme.finance.regreport.attestation.claim;

import java.util.List;

/** A rule a default attestation score must pass. Check returns its problems, or none. */
public interface DefaultAttestationScoreRule {
    List<String> check(DefaultAttestationScore item);
}
