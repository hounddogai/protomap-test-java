package com.acme.finance.regreport.submission.summary;

import java.util.List;

/** A rule a default submission rollup must pass. Check returns its problems, or none. */
public interface DefaultSubmissionRollupRule {
    List<String> check(DefaultSubmissionRollup item);
}
