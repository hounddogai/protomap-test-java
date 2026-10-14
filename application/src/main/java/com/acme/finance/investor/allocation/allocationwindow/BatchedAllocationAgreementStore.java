package com.acme.finance.investor.allocation.allocationwindow;

import java.util.List;
import java.util.Optional;

/** Keeps batched allocation agreements by code. */
public interface BatchedAllocationAgreementStore {
    Optional<BatchedAllocationAgreement> find(String code);

    void save(BatchedAllocationAgreement item);

    boolean remove(String code);

    List<BatchedAllocationAgreement> list();
}
