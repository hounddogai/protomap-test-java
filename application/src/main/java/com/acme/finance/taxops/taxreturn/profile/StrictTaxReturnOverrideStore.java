package com.acme.finance.taxops.taxreturn.profile;

import java.util.List;
import java.util.Optional;

/** Keeps strict tax return overrides by code. */
public interface StrictTaxReturnOverrideStore {
    Optional<StrictTaxReturnOverride> find(String code);

    void save(StrictTaxReturnOverride item);

    boolean remove(String code);

    List<StrictTaxReturnOverride> list();
}
