package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.List;
import java.util.Optional;

/** Keeps attestation drafts by code. */
public interface AttestationDraftStore {
    Optional<AttestationDraft> find(String code);

    void save(AttestationDraft item);

    boolean remove(String code);

    List<AttestationDraft> list();
}
