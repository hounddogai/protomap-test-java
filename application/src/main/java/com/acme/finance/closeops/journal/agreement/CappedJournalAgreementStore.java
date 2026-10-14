package com.acme.finance.closeops.journal.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps capped journal agreements by code. */
public interface CappedJournalAgreementStore {
    Optional<CappedJournalAgreement> find(String code);

    void save(CappedJournalAgreement item);

    boolean remove(String code);

    List<CappedJournalAgreement> list();
}
