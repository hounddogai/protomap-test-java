package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps strict statutory return drafts by code. */
public interface StrictStatutoryReturnDraftStore {
    Optional<StrictStatutoryReturnDraft> find(String code);

    void save(StrictStatutoryReturnDraft item);

    boolean remove(String code);

    List<StrictStatutoryReturnDraft> list();
}
