package com.acme.finance.spendctl.purchasecard.review;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card allocations by code. */
public interface PurchaseCardAllocationStore {
    Optional<PurchaseCardAllocation> find(String code);

    void save(PurchaseCardAllocation item);

    boolean remove(String code);

    List<PurchaseCardAllocation> list();
}
