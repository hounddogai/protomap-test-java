package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.List;
import java.util.Optional;

/** Keeps fallback reconciliation drafts by code. */
public interface FallbackReconciliationDraftStore {
    Optional<FallbackReconciliationDraft> find(String code);

    void save(FallbackReconciliationDraft item);

    boolean remove(String code);

    List<FallbackReconciliationDraft> list();
}
