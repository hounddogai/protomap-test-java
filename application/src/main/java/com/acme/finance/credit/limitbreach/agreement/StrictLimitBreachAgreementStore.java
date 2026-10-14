package com.acme.finance.credit.limitbreach.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps strict limit breach agreements by code. */
public interface StrictLimitBreachAgreementStore {
    Optional<StrictLimitBreachAgreement> find(String code);

    void save(StrictLimitBreachAgreement item);

    boolean remove(String code);

    List<StrictLimitBreachAgreement> list();
}
