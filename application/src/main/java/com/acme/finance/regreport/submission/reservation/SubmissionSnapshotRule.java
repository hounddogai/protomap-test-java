package com.acme.finance.regreport.submission.reservation;

import java.util.List;

/** A rule a submission snapshot must pass. Check returns its problems, or none. */
public interface SubmissionSnapshotRule {
    List<String> check(SubmissionSnapshot item);
}
