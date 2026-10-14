package com.acme.finance.taxops.withholding.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps weighted withholding slots by code. */
public interface WeightedWithholdingSlotStore {
    Optional<WeightedWithholdingSlot> find(String code);

    void save(WeightedWithholdingSlot item);

    boolean remove(String code);

    List<WeightedWithholdingSlot> list();
}
