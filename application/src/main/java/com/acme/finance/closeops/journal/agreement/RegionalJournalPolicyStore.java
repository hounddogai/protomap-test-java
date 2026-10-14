package com.acme.finance.closeops.journal.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps regional journal policies by code. */
public interface RegionalJournalPolicyStore {
    Optional<RegionalJournalPolicy> find(String code);

    void save(RegionalJournalPolicy item);

    boolean remove(String code);

    List<RegionalJournalPolicy> list();
}
