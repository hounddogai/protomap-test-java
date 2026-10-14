package com.acme.finance.revrec.billing.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps billing profiles by code. */
public interface BillingProfileStore {
    Optional<BillingProfile> find(String code);

    void save(BillingProfile item);

    boolean remove(String code);

    List<BillingProfile> list();
}
