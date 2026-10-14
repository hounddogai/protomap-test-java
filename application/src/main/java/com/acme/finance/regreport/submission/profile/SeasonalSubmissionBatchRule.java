package com.acme.finance.regreport.submission.profile;

import java.util.List;

/** A rule a seasonal submission batch must pass. Check returns its problems, or none. */
public interface SeasonalSubmissionBatchRule {
    List<String> check(SeasonalSubmissionBatch item);
}
