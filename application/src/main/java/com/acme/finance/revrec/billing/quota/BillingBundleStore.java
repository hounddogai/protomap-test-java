package com.acme.finance.revrec.billing.quota;

import java.util.List;
import java.util.Optional;

/** Keeps billing bundles by code. */
public interface BillingBundleStore {
    Optional<BillingBundle> find(String code);

    void save(BillingBundle item);

    boolean remove(String code);

    List<BillingBundle> list();
}
