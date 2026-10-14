package com.acme.finance.credit.creditline.segment;

import java.util.List;
import java.util.Optional;

/** Keeps regional credit line slots by code. */
public interface RegionalCreditLineSlotStore {
    Optional<RegionalCreditLineSlot> find(String code);

    void save(RegionalCreditLineSlot item);

    boolean remove(String code);

    List<RegionalCreditLineSlot> list();
}
