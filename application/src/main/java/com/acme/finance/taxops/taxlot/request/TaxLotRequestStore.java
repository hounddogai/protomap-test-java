package com.acme.finance.taxops.taxlot.request;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot requests by code. */
public interface TaxLotRequestStore {
    Optional<TaxLotRequest> find(String code);

    void save(TaxLotRequest item);

    boolean remove(String code);

    List<TaxLotRequest> list();
}
