package com.acme.finance.regreport.attestation.slot;

import java.util.List;

/** A rule a attestation slot must pass. Check returns its problems, or none. */
public interface AttestationSlotRule {
    List<String> check(AttestationSlot item);
}
