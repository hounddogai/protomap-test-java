package com.acme.finance.spendctl.policybreach.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach exceptions by code. */
public interface PolicyBreachExceptionStore {
    Optional<PolicyBreachException> find(String code);

    void save(PolicyBreachException item);

    boolean remove(String code);

    List<PolicyBreachException> list();
}
