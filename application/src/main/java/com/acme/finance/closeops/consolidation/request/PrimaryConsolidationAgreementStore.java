package com.acme.finance.closeops.consolidation.request;

import java.util.List;
import java.util.Optional;

/** Keeps primary consolidation agreements by code. */
public interface PrimaryConsolidationAgreementStore {
    Optional<PrimaryConsolidationAgreement> find(String code);

    void save(PrimaryConsolidationAgreement item);

    boolean remove(String code);

    List<PrimaryConsolidationAgreement> list();
}
