package com.acme.finance.taxops.taxreturn.policy;

import java.util.List;
import java.util.Optional;

/** Keeps tax return requests by code. */
public interface TaxReturnRequestStore {
    Optional<TaxReturnRequest> find(String code);

    void save(TaxReturnRequest item);

    boolean remove(String code);

    List<TaxReturnRequest> list();
}
