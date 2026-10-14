package com.acme.finance.taxops.taxlot.profile;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot profiles by code. */
public interface TaxLotProfileStore {
    Optional<TaxLotProfile> find(String code);

    void save(TaxLotProfile item);

    boolean remove(String code);

    List<TaxLotProfile> list();
}
