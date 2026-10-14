package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.List;
import java.util.Optional;

/** Keeps batched purchase card assignments by code. */
public interface BatchedPurchaseCardAssignmentStore {
    Optional<BatchedPurchaseCardAssignment> find(String code);

    void save(BatchedPurchaseCardAssignment item);

    boolean remove(String code);

    List<BatchedPurchaseCardAssignment> list();
}
