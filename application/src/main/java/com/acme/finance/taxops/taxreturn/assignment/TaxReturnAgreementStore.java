package com.acme.finance.taxops.taxreturn.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps tax return agreements by code. */
public interface TaxReturnAgreementStore {
    Optional<TaxReturnAgreement> find(String code);

    void save(TaxReturnAgreement item);

    boolean remove(String code);

    List<TaxReturnAgreement> list();
}
