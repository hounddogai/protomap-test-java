package com.acme.finance.taxops.taxlot.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot mappings by code. */
public interface TaxLotMappingStore {
    Optional<TaxLotMapping> find(String code);

    void save(TaxLotMapping item);

    boolean remove(String code);

    List<TaxLotMapping> list();
}
