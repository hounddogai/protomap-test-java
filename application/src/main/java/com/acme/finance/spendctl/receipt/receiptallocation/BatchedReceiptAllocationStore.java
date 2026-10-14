package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.List;
import java.util.Optional;

/** Keeps batched receipt allocations by code. */
public interface BatchedReceiptAllocationStore {
    Optional<BatchedReceiptAllocation> find(String code);

    void save(BatchedReceiptAllocation item);

    boolean remove(String code);

    List<BatchedReceiptAllocation> list();
}
