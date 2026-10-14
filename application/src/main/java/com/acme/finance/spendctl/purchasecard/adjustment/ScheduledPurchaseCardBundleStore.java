package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled purchase card bundles by code. */
public interface ScheduledPurchaseCardBundleStore {
    Optional<ScheduledPurchaseCardBundle> find(String code);

    void save(ScheduledPurchaseCardBundle item);

    boolean remove(String code);

    List<ScheduledPurchaseCardBundle> list();
}
