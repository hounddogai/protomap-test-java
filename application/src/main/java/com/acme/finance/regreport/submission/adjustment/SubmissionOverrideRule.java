package com.acme.finance.regreport.submission.adjustment;

import java.util.List;

/** A rule a submission override must pass. Check returns its problems, or none. */
public interface SubmissionOverrideRule {
    List<String> check(SubmissionOverride item);
}
