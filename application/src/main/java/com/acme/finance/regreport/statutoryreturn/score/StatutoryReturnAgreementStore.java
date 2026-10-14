package com.acme.finance.regreport.statutoryreturn.score;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return agreements by code. */
public interface StatutoryReturnAgreementStore {
    Optional<StatutoryReturnAgreement> find(String code);

    void save(StatutoryReturnAgreement item);

    boolean remove(String code);

    List<StatutoryReturnAgreement> list();
}
