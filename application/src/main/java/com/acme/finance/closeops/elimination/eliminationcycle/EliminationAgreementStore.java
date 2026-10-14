package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.List;
import java.util.Optional;

/** Keeps elimination agreements by code. */
public interface EliminationAgreementStore {
    Optional<EliminationAgreement> find(String code);

    void save(EliminationAgreement item);

    boolean remove(String code);

    List<EliminationAgreement> list();
}
