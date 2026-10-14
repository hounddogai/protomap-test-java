package com.acme.finance.taxops.taxreturn.window;

import java.util.List;
import java.util.Optional;

/** Keeps global tax return policies by code. */
public interface GlobalTaxReturnPolicyStore {
    Optional<GlobalTaxReturnPolicy> find(String code);

    void save(GlobalTaxReturnPolicy item);

    boolean remove(String code);

    List<GlobalTaxReturnPolicy> list();
}
