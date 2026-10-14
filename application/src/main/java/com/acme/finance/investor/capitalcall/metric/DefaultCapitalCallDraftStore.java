package com.acme.finance.investor.capitalcall.metric;

import java.util.List;
import java.util.Optional;

/** Keeps default capital call drafts by code. */
public interface DefaultCapitalCallDraftStore {
    Optional<DefaultCapitalCallDraft> find(String code);

    void save(DefaultCapitalCallDraft item);

    boolean remove(String code);

    List<DefaultCapitalCallDraft> list();
}
