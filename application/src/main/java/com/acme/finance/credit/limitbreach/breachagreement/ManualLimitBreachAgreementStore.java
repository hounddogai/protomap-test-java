package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.List;
import java.util.Optional;

/** Keeps manual limit breach agreements by code. */
public interface ManualLimitBreachAgreementStore {
    Optional<ManualLimitBreachAgreement> find(String code);

    void save(ManualLimitBreachAgreement item);

    boolean remove(String code);

    List<ManualLimitBreachAgreement> list();
}
