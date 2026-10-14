package com.acme.finance.taxops.taxreturn.group;

import java.util.List;
import java.util.Optional;

/** Keeps tax return slots by code. */
public interface TaxReturnSlotStore {
    Optional<TaxReturnSlot> find(String code);

    void save(TaxReturnSlot item);

    boolean remove(String code);

    List<TaxReturnSlot> list();
}
