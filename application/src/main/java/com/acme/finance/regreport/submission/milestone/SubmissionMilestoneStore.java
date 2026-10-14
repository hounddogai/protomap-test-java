package com.acme.finance.regreport.submission.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps submission milestones by code. */
public interface SubmissionMilestoneStore {
    Optional<SubmissionMilestone> find(String code);

    void save(SubmissionMilestone item);

    boolean remove(String code);

    List<SubmissionMilestone> list();
}
