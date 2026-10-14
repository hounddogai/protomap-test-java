package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.List;

/** A rule a attestation override must pass. Check returns its problems, or none. */
public interface AttestationOverrideRule {
    List<String> check(AttestationOverride item);
}
