package com.acme.finance.closeops.accrual.digest;

import java.util.List;
import java.util.Optional;

/** Keeps accrual agreements by code. */
public interface AccrualAgreementStore {
    Optional<AccrualAgreement> find(String code);

    void save(AccrualAgreement item);

    boolean remove(String code);

    List<AccrualAgreement> list();
}
