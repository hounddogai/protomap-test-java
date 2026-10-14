package com.acme.finance.taxops.taxlot.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps pending tax lot drafts by code. */
public interface PendingTaxLotDraftStore {
    Optional<PendingTaxLotDraft> find(String code);

    void save(PendingTaxLotDraft item);

    boolean remove(String code);

    List<PendingTaxLotDraft> list();
}
