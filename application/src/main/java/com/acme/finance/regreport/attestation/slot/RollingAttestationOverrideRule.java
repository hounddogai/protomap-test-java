package com.acme.finance.regreport.attestation.slot;

import java.util.List;

/** A rule a rolling attestation override must pass. Check returns its problems, or none. */
public interface RollingAttestationOverrideRule {
    List<String> check(RollingAttestationOverride item);
}
