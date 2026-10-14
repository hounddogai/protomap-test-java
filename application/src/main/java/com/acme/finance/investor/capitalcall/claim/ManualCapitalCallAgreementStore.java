package com.acme.finance.investor.capitalcall.claim;

import java.util.List;
import java.util.Optional;

/** Keeps manual capital call agreements by code. */
public interface ManualCapitalCallAgreementStore {
    Optional<ManualCapitalCallAgreement> find(String code);

    void save(ManualCapitalCallAgreement item);

    boolean remove(String code);

    List<ManualCapitalCallAgreement> list();
}
