package com.acme.finance.investor.allocation.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps allocation agreements by code. */
public interface AllocationAgreementStore {
    Optional<AllocationAgreement> find(String code);

    void save(AllocationAgreement item);

    boolean remove(String code);

    List<AllocationAgreement> list();
}
