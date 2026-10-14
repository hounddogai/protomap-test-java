package com.acme.finance.taxops.withholding.slot;

import java.util.List;
import java.util.Optional;

/** Keeps withholding slots by code. */
public interface WithholdingSlotStore {
    Optional<WithholdingSlot> find(String code);

    void save(WithholdingSlot item);

    boolean remove(String code);

    List<WithholdingSlot> list();
}
