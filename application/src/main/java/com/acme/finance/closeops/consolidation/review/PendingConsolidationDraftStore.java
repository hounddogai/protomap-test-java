package com.acme.finance.closeops.consolidation.review;

import java.util.List;
import java.util.Optional;

/** Keeps pending consolidation drafts by code. */
public interface PendingConsolidationDraftStore {
    Optional<PendingConsolidationDraft> find(String code);

    void save(PendingConsolidationDraft item);

    boolean remove(String code);

    List<PendingConsolidationDraft> list();
}
