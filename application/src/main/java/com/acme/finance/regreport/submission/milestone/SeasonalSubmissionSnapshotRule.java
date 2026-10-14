package com.acme.finance.regreport.submission.milestone;

import java.util.List;

/** A rule a seasonal submission snapshot must pass. Check returns its problems, or none. */
public interface SeasonalSubmissionSnapshotRule {
    List<String> check(SeasonalSubmissionSnapshot item);
}
