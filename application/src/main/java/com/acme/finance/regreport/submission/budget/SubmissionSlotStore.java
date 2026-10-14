package com.acme.finance.regreport.submission.budget;

import java.util.List;
import java.util.Optional;

/** Keeps submission slots by code. */
public interface SubmissionSlotStore {
    Optional<SubmissionSlot> find(String code);

    void save(SubmissionSlot item);

    boolean remove(String code);

    List<SubmissionSlot> list();
}
