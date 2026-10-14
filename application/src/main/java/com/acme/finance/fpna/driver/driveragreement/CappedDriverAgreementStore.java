package com.acme.finance.fpna.driver.driveragreement;

import java.util.List;
import java.util.Optional;

/** Keeps capped driver agreements by code. */
public interface CappedDriverAgreementStore {
    Optional<CappedDriverAgreement> find(String code);

    void save(CappedDriverAgreement item);

    boolean remove(String code);

    List<CappedDriverAgreement> list();
}
