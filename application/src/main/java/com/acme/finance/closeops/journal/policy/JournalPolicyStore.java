package com.acme.finance.closeops.journal.policy;

import java.util.List;
import java.util.Optional;

/** Keeps journal policies by code. */
public interface JournalPolicyStore {
    Optional<JournalPolicy> find(String code);

    void save(JournalPolicy item);

    boolean remove(String code);

    List<JournalPolicy> list();
}
