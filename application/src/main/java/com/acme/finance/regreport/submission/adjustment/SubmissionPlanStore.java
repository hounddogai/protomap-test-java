package com.acme.finance.regreport.submission.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps submission plans by code. */
public interface SubmissionPlanStore {
    Optional<SubmissionPlan> find(String code);

    void save(SubmissionPlan item);

    boolean remove(String code);

    List<SubmissionPlan> list();
}
