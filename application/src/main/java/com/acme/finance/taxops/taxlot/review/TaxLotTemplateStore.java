package com.acme.finance.taxops.taxlot.review;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot templates by code. */
public interface TaxLotTemplateStore {
    Optional<TaxLotTemplate> find(String code);

    void save(TaxLotTemplate item);

    boolean remove(String code);

    List<TaxLotTemplate> list();
}
