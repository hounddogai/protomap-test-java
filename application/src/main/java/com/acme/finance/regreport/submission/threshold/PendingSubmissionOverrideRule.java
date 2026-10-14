package com.acme.finance.regreport.submission.threshold;

import java.util.List;

/** A rule a pending submission override must pass. Check returns its problems, or none. */
public interface PendingSubmissionOverrideRule {
    List<String> check(PendingSubmissionOverride item);
}
