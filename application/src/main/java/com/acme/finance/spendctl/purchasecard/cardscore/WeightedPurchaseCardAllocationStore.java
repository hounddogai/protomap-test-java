package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.List;
import java.util.Optional;

/** Keeps weighted purchase card allocations by code. */
public interface WeightedPurchaseCardAllocationStore {
    Optional<WeightedPurchaseCardAllocation> find(String code);

    void save(WeightedPurchaseCardAllocation item);

    boolean remove(String code);

    List<WeightedPurchaseCardAllocation> list();
}
