package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps weighted purchase card bundles by code. */
public interface WeightedPurchaseCardBundleStore {
    Optional<WeightedPurchaseCardBundle> find(String code);

    void save(WeightedPurchaseCardBundle item);

    boolean remove(String code);

    List<WeightedPurchaseCardBundle> list();
}
