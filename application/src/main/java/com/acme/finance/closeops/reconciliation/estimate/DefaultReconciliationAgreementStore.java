package com.acme.finance.closeops.reconciliation.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps default reconciliation agreements by code. */
public interface DefaultReconciliationAgreementStore {
    Optional<DefaultReconciliationAgreement> find(String code);

    void save(DefaultReconciliationAgreement item);

    boolean remove(String code);

    List<DefaultReconciliationAgreement> list();
}
