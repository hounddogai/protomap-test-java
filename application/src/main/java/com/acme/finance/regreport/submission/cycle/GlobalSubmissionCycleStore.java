package com.acme.finance.regreport.submission.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps global submission cycles by code. */
public interface GlobalSubmissionCycleStore {
    Optional<GlobalSubmissionCycle> find(String code);

    void save(GlobalSubmissionCycle item);

    boolean remove(String code);

    List<GlobalSubmissionCycle> list();
}
