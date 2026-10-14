package com.acme.finance.taxops.taxlot.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive tax lot drafts by code. */
public interface AdaptiveTaxLotDraftStore {
    Optional<AdaptiveTaxLotDraft> find(String code);

    void save(AdaptiveTaxLotDraft item);

    boolean remove(String code);

    List<AdaptiveTaxLotDraft> list();
}
