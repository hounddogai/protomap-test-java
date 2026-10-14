package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.List;
import java.util.Optional;

/** Keeps lenient withholding slots by code. */
public interface LenientWithholdingSlotStore {
    Optional<LenientWithholdingSlot> find(String code);

    void save(LenientWithholdingSlot item);

    boolean remove(String code);

    List<LenientWithholdingSlot> list();
}
