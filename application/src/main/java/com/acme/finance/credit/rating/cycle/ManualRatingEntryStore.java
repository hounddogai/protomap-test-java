package com.acme.finance.credit.rating.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps manual rating entries by code. */
public interface ManualRatingEntryStore {
    Optional<ManualRatingEntry> find(String code);

    void save(ManualRatingEntry item);

    boolean remove(String code);

    List<ManualRatingEntry> list();
}
