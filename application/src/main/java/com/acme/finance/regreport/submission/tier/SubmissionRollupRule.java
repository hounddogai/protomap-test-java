package com.acme.finance.regreport.submission.tier;

import java.util.List;

/** A rule a submission rollup must pass. Check returns its problems, or none. */
public interface SubmissionRollupRule {
    List<String> check(SubmissionRollup item);
}
