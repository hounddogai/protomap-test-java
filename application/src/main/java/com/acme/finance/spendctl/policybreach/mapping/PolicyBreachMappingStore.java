package com.acme.finance.spendctl.policybreach.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach mappings by code. */
public interface PolicyBreachMappingStore {
    Optional<PolicyBreachMapping> find(String code);

    void save(PolicyBreachMapping item);

    boolean remove(String code);

    List<PolicyBreachMapping> list();
}
