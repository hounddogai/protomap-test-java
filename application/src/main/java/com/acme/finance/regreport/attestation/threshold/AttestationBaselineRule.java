package com.acme.finance.regreport.attestation.threshold;

import java.util.List;

/** A rule a attestation baseline must pass. Check returns its problems, or none. */
public interface AttestationBaselineRule {
    List<String> check(AttestationBaseline item);
}
