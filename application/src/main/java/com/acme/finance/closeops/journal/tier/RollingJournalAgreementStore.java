package com.acme.finance.closeops.journal.tier;

import java.util.List;
import java.util.Optional;

/** Keeps rolling journal agreements by code. */
public interface RollingJournalAgreementStore {
    Optional<RollingJournalAgreement> find(String code);

    void save(RollingJournalAgreement item);

    boolean remove(String code);

    List<RollingJournalAgreement> list();
}
