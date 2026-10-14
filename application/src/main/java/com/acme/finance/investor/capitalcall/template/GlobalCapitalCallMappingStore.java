package com.acme.finance.investor.capitalcall.template;

import java.util.List;
import java.util.Optional;

/** Keeps global capital call mappings by code. */
public interface GlobalCapitalCallMappingStore {
    Optional<GlobalCapitalCallMapping> find(String code);

    void save(GlobalCapitalCallMapping item);

    boolean remove(String code);

    List<GlobalCapitalCallMapping> list();
}
