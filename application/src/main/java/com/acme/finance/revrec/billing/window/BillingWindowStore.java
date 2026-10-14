package com.acme.finance.revrec.billing.window;

import java.util.List;
import java.util.Optional;

/** Keeps billing windows by code. */
public interface BillingWindowStore {
    Optional<BillingWindow> find(String code);

    void save(BillingWindow item);

    boolean remove(String code);

    List<BillingWindow> list();
}
