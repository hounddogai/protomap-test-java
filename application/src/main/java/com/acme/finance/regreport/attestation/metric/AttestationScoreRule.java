package com.acme.finance.regreport.attestation.metric;

import java.util.List;

/** A rule a attestation score must pass. Check returns its problems, or none. */
public interface AttestationScoreRule {
    List<String> check(AttestationScore item);
}
