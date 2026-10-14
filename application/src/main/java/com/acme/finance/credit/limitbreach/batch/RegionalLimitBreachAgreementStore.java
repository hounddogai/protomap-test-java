package com.acme.finance.credit.limitbreach.batch;

import java.util.List;
import java.util.Optional;

/** Keeps regional limit breach agreements by code. */
public interface RegionalLimitBreachAgreementStore {
    Optional<RegionalLimitBreachAgreement> find(String code);

    void save(RegionalLimitBreachAgreement item);

    boolean remove(String code);

    List<RegionalLimitBreachAgreement> list();
}
