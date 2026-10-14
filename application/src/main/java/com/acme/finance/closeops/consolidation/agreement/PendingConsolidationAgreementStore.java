package com.acme.finance.closeops.consolidation.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps pending consolidation agreements by code. */
public interface PendingConsolidationAgreementStore {
    Optional<PendingConsolidationAgreement> find(String code);

    void save(PendingConsolidationAgreement item);

    boolean remove(String code);

    List<PendingConsolidationAgreement> list();
}
