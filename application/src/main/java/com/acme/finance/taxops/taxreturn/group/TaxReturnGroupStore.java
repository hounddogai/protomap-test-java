package com.acme.finance.taxops.taxreturn.group;

import java.util.List;
import java.util.Optional;

/** Keeps tax return groups by code. */
public interface TaxReturnGroupStore {
    Optional<TaxReturnGroup> find(String code);

    void save(TaxReturnGroup item);

    boolean remove(String code);

    List<TaxReturnGroup> list();
}
