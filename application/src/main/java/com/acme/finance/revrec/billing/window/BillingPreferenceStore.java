package com.acme.finance.revrec.billing.window;

import java.util.List;
import java.util.Optional;

/** Keeps billing preferences by code. */
public interface BillingPreferenceStore {
    Optional<BillingPreference> find(String code);

    void save(BillingPreference item);

    boolean remove(String code);

    List<BillingPreference> list();
}
