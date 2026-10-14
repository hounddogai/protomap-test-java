package com.acme.finance.closeops.journal.score;

import java.util.List;
import java.util.Optional;

/** Keeps journal scores by code. */
public interface JournalScoreStore {
    Optional<JournalScore> find(String code);

    void save(JournalScore item);

    boolean remove(String code);

    List<JournalScore> list();
}
