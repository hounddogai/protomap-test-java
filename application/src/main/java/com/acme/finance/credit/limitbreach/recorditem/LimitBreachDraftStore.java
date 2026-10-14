package com.acme.finance.credit.limitbreach.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach drafts by code. */
public interface LimitBreachDraftStore {
    Optional<LimitBreachDraft> find(String code);

    void save(LimitBreachDraft item);

    boolean remove(String code);

    List<LimitBreachDraft> list();
}
