package com.acme.finance.taxops.taxlot.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps default tax lot drafts by code. */
public interface DefaultTaxLotDraftStore {
    Optional<DefaultTaxLotDraft> find(String code);

    void save(DefaultTaxLotDraft item);

    boolean remove(String code);

    List<DefaultTaxLotDraft> list();
}
