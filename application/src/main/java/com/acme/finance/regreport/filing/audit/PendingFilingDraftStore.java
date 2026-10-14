package com.acme.finance.regreport.filing.audit;

import java.util.List;
import java.util.Optional;

/** Keeps pending filing drafts by code. */
public interface PendingFilingDraftStore {
    Optional<PendingFilingDraft> find(String code);

    void save(PendingFilingDraft item);

    boolean remove(String code);

    List<PendingFilingDraft> list();
}
