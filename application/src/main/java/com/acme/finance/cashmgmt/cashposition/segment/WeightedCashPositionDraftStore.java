package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.List;
import java.util.Optional;

/** Keeps weighted cash position drafts by code. */
public interface WeightedCashPositionDraftStore {
    Optional<WeightedCashPositionDraft> find(String code);

    void save(WeightedCashPositionDraft item);

    boolean remove(String code);

    List<WeightedCashPositionDraft> list();
}
