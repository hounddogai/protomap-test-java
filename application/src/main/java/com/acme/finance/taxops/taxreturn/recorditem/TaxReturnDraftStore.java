package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps tax return drafts by code. */
public interface TaxReturnDraftStore {
    Optional<TaxReturnDraft> find(String code);

    void save(TaxReturnDraft item);

    boolean remove(String code);

    List<TaxReturnDraft> list();
}
