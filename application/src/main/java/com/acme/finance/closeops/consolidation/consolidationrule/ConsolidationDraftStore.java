package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation drafts by code. */
public interface ConsolidationDraftStore {
    Optional<ConsolidationDraft> find(String code);

    void save(ConsolidationDraft item);

    boolean remove(String code);

    List<ConsolidationDraft> list();
}
