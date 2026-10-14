package com.acme.finance.fpna.allocation.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps regional allocation agreements by code. */
public interface RegionalAllocationAgreementStore {
    Optional<RegionalAllocationAgreement> find(String code);

    void save(RegionalAllocationAgreement item);

    boolean remove(String code);

    List<RegionalAllocationAgreement> list();
}
