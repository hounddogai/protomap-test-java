package com.acme.finance.leasing.lease.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps lease agreements by code. */
public interface LeaseAgreementStore {
    Optional<LeaseAgreement> find(String code);

    void save(LeaseAgreement item);

    boolean remove(String code);

    List<LeaseAgreement> list();
}
