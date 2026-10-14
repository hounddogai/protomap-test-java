package com.acme.finance.regreport.submission.draft;

import java.util.List;
import java.util.Optional;

/** Keeps weighted submission cycles by code. */
public interface WeightedSubmissionCycleStore {
    Optional<WeightedSubmissionCycle> find(String code);

    void save(WeightedSubmissionCycle item);

    boolean remove(String code);

    List<WeightedSubmissionCycle> list();
}
