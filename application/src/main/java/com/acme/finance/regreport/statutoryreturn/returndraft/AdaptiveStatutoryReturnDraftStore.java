package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive statutory return drafts by code. */
public interface AdaptiveStatutoryReturnDraftStore {
    Optional<AdaptiveStatutoryReturnDraft> find(String code);

    void save(AdaptiveStatutoryReturnDraft item);

    boolean remove(String code);

    List<AdaptiveStatutoryReturnDraft> list();
}
