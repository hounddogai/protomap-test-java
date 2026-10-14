package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.List;
import java.util.Optional;

/** Keeps rolling tax return groups by code. */
public interface RollingTaxReturnGroupStore {
    Optional<RollingTaxReturnGroup> find(String code);

    void save(RollingTaxReturnGroup item);

    boolean remove(String code);

    List<RollingTaxReturnGroup> list();
}
