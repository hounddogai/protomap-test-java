package com.acme.finance.closeops.reconciliation.rule;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation drafts by code. */
public interface ReconciliationDraftStore {
    Optional<ReconciliationDraft> find(String code);

    void save(ReconciliationDraft item);

    boolean remove(String code);

    List<ReconciliationDraft> list();
}
