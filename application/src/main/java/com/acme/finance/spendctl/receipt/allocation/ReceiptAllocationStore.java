package com.acme.finance.spendctl.receipt.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps receipt allocations by code. */
public interface ReceiptAllocationStore {
    Optional<ReceiptAllocation> find(String code);

    void save(ReceiptAllocation item);

    boolean remove(String code);

    List<ReceiptAllocation> list();
}
