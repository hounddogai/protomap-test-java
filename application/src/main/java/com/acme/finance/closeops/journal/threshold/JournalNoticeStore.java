package com.acme.finance.closeops.journal.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps journal notices by code. */
public interface JournalNoticeStore {
    Optional<JournalNotice> find(String code);

    void save(JournalNotice item);

    boolean remove(String code);

    List<JournalNotice> list();
}
