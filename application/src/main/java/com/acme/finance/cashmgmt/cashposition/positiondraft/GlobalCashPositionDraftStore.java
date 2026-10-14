package com.acme.finance.cashmgmt.cashposition.positiondraft;

import java.util.List;
import java.util.Optional;

/** Keeps global cash position drafts by code. */
public interface GlobalCashPositionDraftStore {
    Optional<GlobalCashPositionDraft> find(String code);

    void save(GlobalCashPositionDraft item);

    boolean remove(String code);

    List<GlobalCashPositionDraft> list();
}
