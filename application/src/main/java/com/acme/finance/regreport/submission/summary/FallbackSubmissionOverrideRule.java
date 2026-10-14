package com.acme.finance.regreport.submission.summary;

import java.util.List;

/** A rule a fallback submission override must pass. Check returns its problems, or none. */
public interface FallbackSubmissionOverrideRule {
    List<String> check(FallbackSubmissionOverride item);
}
