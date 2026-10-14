package com.acme.finance.taxops.taxlot.entry;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot entries by code. */
public interface TaxLotEntryStore {
    Optional<TaxLotEntry> find(String code);

    void save(TaxLotEntry item);

    boolean remove(String code);

    List<TaxLotEntry> list();
}
