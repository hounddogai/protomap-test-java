package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.List;

/** A rule a attestation variance must pass. Check returns its problems, or none. */
public interface AttestationVarianceRule {
    List<String> check(AttestationVariance item);
}
