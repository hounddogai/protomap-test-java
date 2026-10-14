package com.acme.finance.credit.creditline.slot;

import java.util.List;
import java.util.Optional;

/** Keeps credit line slots by code. */
public interface CreditLineSlotStore {
    Optional<CreditLineSlot> find(String code);

    void save(CreditLineSlot item);

    boolean remove(String code);

    List<CreditLineSlot> list();
}
