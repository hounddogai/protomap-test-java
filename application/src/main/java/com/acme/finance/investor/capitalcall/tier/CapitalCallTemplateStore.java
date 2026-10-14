package com.acme.finance.investor.capitalcall.tier;

import java.util.List;
import java.util.Optional;

/** Keeps capital call templates by code. */
public interface CapitalCallTemplateStore {
    Optional<CapitalCallTemplate> find(String code);

    void save(CapitalCallTemplate item);

    boolean remove(String code);

    List<CapitalCallTemplate> list();
}
