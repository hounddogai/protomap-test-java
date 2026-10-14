package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.List;

/** A rule a attestation batch must pass. Check returns its problems, or none. */
public interface AttestationBatchRule {
    List<String> check(AttestationBatch item);
}
