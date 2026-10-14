package com.acme.finance.taxops.withholding.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps strict withholding slots by code. */
public interface StrictWithholdingSlotStore {
    Optional<StrictWithholdingSlot> find(String code);

    void save(StrictWithholdingSlot item);

    boolean remove(String code);

    List<StrictWithholdingSlot> list();
}
