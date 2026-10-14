package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.List;

/** A rule a attestation adjustment must pass. Check returns its problems, or none. */
public interface AttestationAdjustmentRule {
    List<String> check(AttestationAdjustment item);
}
