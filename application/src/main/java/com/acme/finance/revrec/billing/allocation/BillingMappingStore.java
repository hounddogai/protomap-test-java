package com.acme.finance.revrec.billing.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps billing mappings by code. */
public interface BillingMappingStore {
    Optional<BillingMapping> find(String code);

    void save(BillingMapping item);

    boolean remove(String code);

    List<BillingMapping> list();
}
