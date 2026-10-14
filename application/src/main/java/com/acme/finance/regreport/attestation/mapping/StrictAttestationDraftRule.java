package com.acme.finance.regreport.attestation.mapping;

import java.util.List;

/** A rule a strict attestation draft must pass. Check returns its problems, or none. */
public interface StrictAttestationDraftRule {
    List<String> check(StrictAttestationDraft item);
}
