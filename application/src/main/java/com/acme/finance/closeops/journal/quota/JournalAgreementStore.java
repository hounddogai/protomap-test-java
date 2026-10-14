package com.acme.finance.closeops.journal.quota;

import java.util.List;
import java.util.Optional;

/** Keeps journal agreements by code. */
public interface JournalAgreementStore {
    Optional<JournalAgreement> find(String code);

    void save(JournalAgreement item);

    boolean remove(String code);

    List<JournalAgreement> list();
}
