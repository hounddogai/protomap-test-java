package com.acme.finance.revrec.billing.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps billing overrides by code. */
public interface BillingOverrideStore {
    Optional<BillingOverride> find(String code);

    void save(BillingOverride item);

    boolean remove(String code);

    List<BillingOverride> list();
}
