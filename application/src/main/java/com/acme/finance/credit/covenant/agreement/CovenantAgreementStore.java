package com.acme.finance.credit.covenant.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps covenant agreements by code. */
public interface CovenantAgreementStore {
    Optional<CovenantAgreement> find(String code);

    void save(CovenantAgreement item);

    boolean remove(String code);

    List<CovenantAgreement> list();
}
