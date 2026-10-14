package com.acme.finance.leasing.renewal.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps weighted renewal agreements by code. */
public interface WeightedRenewalAgreementStore {
    Optional<WeightedRenewalAgreement> find(String code);

    void save(WeightedRenewalAgreement item);

    boolean remove(String code);

    List<WeightedRenewalAgreement> list();
}
