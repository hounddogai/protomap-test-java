package com.acme.finance.taxops.withholding.template;

import java.util.List;
import java.util.Optional;

/** Keeps fallback withholding slots by code. */
public interface FallbackWithholdingSlotStore {
    Optional<FallbackWithholdingSlot> find(String code);

    void save(FallbackWithholdingSlot item);

    boolean remove(String code);

    List<FallbackWithholdingSlot> list();
}
