package com.acme.finance.taxops.taxreturn.policy;

import java.util.List;
import java.util.Optional;

/** Keeps strict tax return policies by code. */
public interface StrictTaxReturnPolicyStore {
    Optional<StrictTaxReturnPolicy> find(String code);

    void save(StrictTaxReturnPolicy item);

    boolean remove(String code);

    List<StrictTaxReturnPolicy> list();
}
