package com.acme.finance.taxops.taxreturn.draft;

import java.util.List;
import java.util.Optional;

/** Keeps default tax return requests by code. */
public interface DefaultTaxReturnRequestStore {
    Optional<DefaultTaxReturnRequest> find(String code);

    void save(DefaultTaxReturnRequest item);

    boolean remove(String code);

    List<DefaultTaxReturnRequest> list();
}
