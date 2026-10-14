package com.acme.finance.taxops.taxlot.group;

import java.util.List;
import java.util.Optional;

/** Keeps default tax lot groups by code. */
public interface DefaultTaxLotGroupStore {
    Optional<DefaultTaxLotGroup> find(String code);

    void save(DefaultTaxLotGroup item);

    boolean remove(String code);

    List<DefaultTaxLotGroup> list();
}
