package com.acme.finance.regreport.attestation.cycle;

import java.util.List;

/** A rule a adaptive attestation slot must pass. Check returns its problems, or none. */
public interface AdaptiveAttestationSlotRule {
    List<String> check(AdaptiveAttestationSlot item);
}
