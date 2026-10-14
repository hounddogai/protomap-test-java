package com.acme.finance.investor.capitalcall.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps pending capital call drafts by code. */
public interface PendingCapitalCallDraftStore {
    Optional<PendingCapitalCallDraft> find(String code);

    void save(PendingCapitalCallDraft item);

    boolean remove(String code);

    List<PendingCapitalCallDraft> list();
}
