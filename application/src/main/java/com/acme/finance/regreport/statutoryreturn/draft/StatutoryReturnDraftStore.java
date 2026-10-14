package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return drafts by code. */
public interface StatutoryReturnDraftStore {
    Optional<StatutoryReturnDraft> find(String code);

    void save(StatutoryReturnDraft item);

    boolean remove(String code);

    List<StatutoryReturnDraft> list();
}
