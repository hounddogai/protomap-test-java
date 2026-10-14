package com.acme.finance.closeops.elimination.draft;

import java.util.List;
import java.util.Optional;

/** Keeps elimination drafts by code. */
public interface EliminationDraftStore {
    Optional<EliminationDraft> find(String code);

    void save(EliminationDraft item);

    boolean remove(String code);

    List<EliminationDraft> list();
}
