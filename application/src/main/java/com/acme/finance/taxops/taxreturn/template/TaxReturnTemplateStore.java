package com.acme.finance.taxops.taxreturn.template;

import java.util.List;
import java.util.Optional;

/** Keeps tax return templates by code. */
public interface TaxReturnTemplateStore {
    Optional<TaxReturnTemplate> find(String code);

    void save(TaxReturnTemplate item);

    boolean remove(String code);

    List<TaxReturnTemplate> list();
}
