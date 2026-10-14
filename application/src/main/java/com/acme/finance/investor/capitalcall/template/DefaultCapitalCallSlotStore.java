package com.acme.finance.investor.capitalcall.template;

import java.util.List;
import java.util.Optional;

/** Keeps default capital call slots by code. */
public interface DefaultCapitalCallSlotStore {
    Optional<DefaultCapitalCallSlot> find(String code);

    void save(DefaultCapitalCallSlot item);

    boolean remove(String code);

    List<DefaultCapitalCallSlot> list();
}
