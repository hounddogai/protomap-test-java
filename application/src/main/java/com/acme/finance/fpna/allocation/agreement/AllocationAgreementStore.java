package com.acme.finance.fpna.allocation.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps allocation agreements by code. */
public interface AllocationAgreementStore {
    Optional<AllocationAgreement> find(String code);

    void save(AllocationAgreement item);

    boolean remove(String code);

    List<AllocationAgreement> list();
}
