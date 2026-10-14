package com.acme.finance.regreport.attestation.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps strict attestation drafts by code. */
public interface StrictAttestationDraftStore {
    Optional<StrictAttestationDraft> find(String code);

    void save(StrictAttestationDraft item);

    boolean remove(String code);

    List<StrictAttestationDraft> list();
}
