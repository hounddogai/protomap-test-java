package com.acme.finance.investor.capitalcall.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps global capital call slots by code. */
public interface GlobalCapitalCallSlotStore {
    Optional<GlobalCapitalCallSlot> find(String code);

    void save(GlobalCapitalCallSlot item);

    boolean remove(String code);

    List<GlobalCapitalCallSlot> list();
}
