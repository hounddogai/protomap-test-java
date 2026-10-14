package com.acme.finance.regreport.attestation.threshold;

import java.util.List;

/** A rule a attestation bundle must pass. Check returns its problems, or none. */
public interface AttestationBundleRule {
    List<String> check(AttestationBundle item);
}
