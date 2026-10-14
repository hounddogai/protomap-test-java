package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.List;
import java.util.Optional;

/** Keeps strict reconciliation drafts by code. */
public interface StrictReconciliationDraftStore {
    Optional<StrictReconciliationDraft> find(String code);

    void save(StrictReconciliationDraft item);

    boolean remove(String code);

    List<StrictReconciliationDraft> list();
}
