package com.acme.finance.credit.limitbreach.group;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach agreements by code. */
public interface LimitBreachAgreementStore {
    Optional<LimitBreachAgreement> find(String code);

    void save(LimitBreachAgreement item);

    boolean remove(String code);

    List<LimitBreachAgreement> list();
}
