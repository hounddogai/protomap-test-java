package com.acme.finance.closeops.accrual.quota;

import java.util.List;
import java.util.Optional;

/** Keeps accrual slots by code. */
public interface AccrualSlotStore {
    Optional<AccrualSlot> find(String code);

    void save(AccrualSlot item);

    boolean remove(String code);

    List<AccrualSlot> list();
}
