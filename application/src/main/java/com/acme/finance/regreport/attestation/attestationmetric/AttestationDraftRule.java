package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.List;

/** A rule a attestation draft must pass. Check returns its problems, or none. */
public interface AttestationDraftRule {
    List<String> check(AttestationDraft item);
}
