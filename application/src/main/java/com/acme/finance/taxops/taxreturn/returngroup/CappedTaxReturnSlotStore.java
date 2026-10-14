package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.List;
import java.util.Optional;

/** Keeps capped tax return slots by code. */
public interface CappedTaxReturnSlotStore {
    Optional<CappedTaxReturnSlot> find(String code);

    void save(CappedTaxReturnSlot item);

    boolean remove(String code);

    List<CappedTaxReturnSlot> list();
}
