package com.acme.finance.taxops.taxlot.batch;

import java.util.List;
import java.util.Optional;

/** Keeps default tax lot mappings by code. */
public interface DefaultTaxLotMappingStore {
    Optional<DefaultTaxLotMapping> find(String code);

    void save(DefaultTaxLotMapping item);

    boolean remove(String code);

    List<DefaultTaxLotMapping> list();
}
