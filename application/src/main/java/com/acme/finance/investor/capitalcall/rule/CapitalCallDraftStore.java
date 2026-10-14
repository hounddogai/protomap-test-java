package com.acme.finance.investor.capitalcall.rule;

import java.util.List;
import java.util.Optional;

/** Keeps capital call drafts by code. */
public interface CapitalCallDraftStore {
    Optional<CapitalCallDraft> find(String code);

    void save(CapitalCallDraft item);

    boolean remove(String code);

    List<CapitalCallDraft> list();
}
