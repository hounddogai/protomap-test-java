package com.acme.finance.spendctl.receipt.draft;

import java.util.List;
import java.util.Optional;

/** Keeps pending receipt allocations by code. */
public interface PendingReceiptAllocationStore {
    Optional<PendingReceiptAllocation> find(String code);

    void save(PendingReceiptAllocation item);

    boolean remove(String code);

    List<PendingReceiptAllocation> list();
}
