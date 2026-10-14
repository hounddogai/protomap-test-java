package com.acme.finance.cashmgmt.cashposition.draft;

import java.util.List;
import java.util.Optional;

/** Keeps cash position drafts by code. */
public interface CashPositionDraftStore {
    Optional<CashPositionDraft> find(String code);

    void save(CashPositionDraft item);

    boolean remove(String code);

    List<CashPositionDraft> list();
}
