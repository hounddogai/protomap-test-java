package com.acme.finance.taxops.taxlot.exception;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot slots by code. */
public interface TaxLotSlotStore {
    Optional<TaxLotSlot> find(String code);

    void save(TaxLotSlot item);

    boolean remove(String code);

    List<TaxLotSlot> list();
}
