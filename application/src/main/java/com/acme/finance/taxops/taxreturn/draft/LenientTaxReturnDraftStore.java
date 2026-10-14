package com.acme.finance.taxops.taxreturn.draft;

import java.util.List;
import java.util.Optional;

/** Keeps lenient tax return drafts by code. */
public interface LenientTaxReturnDraftStore {
    Optional<LenientTaxReturnDraft> find(String code);

    void save(LenientTaxReturnDraft item);

    boolean remove(String code);

    List<LenientTaxReturnDraft> list();
}
