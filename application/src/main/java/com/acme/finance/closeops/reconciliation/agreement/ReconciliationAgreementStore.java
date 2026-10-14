package com.acme.finance.closeops.reconciliation.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation agreements by code. */
public interface ReconciliationAgreementStore {
    Optional<ReconciliationAgreement> find(String code);

    void save(ReconciliationAgreement item);

    boolean remove(String code);

    List<ReconciliationAgreement> list();
}
