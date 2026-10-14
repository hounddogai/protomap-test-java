package com.acme.finance.regreport.submission.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps submission assignments by code. */
public interface SubmissionAssignmentStore {
    Optional<SubmissionAssignment> find(String code);

    void save(SubmissionAssignment item);

    boolean remove(String code);

    List<SubmissionAssignment> list();
}
