package com.acme.finance.taxops.taxreturn.draft;

import java.util.List;
import java.util.Optional;

/** Keeps tax return exceptions by code. */
public interface TaxReturnExceptionStore {
    Optional<TaxReturnException> find(String code);

    void save(TaxReturnException item);

    boolean remove(String code);

    List<TaxReturnException> list();
}
