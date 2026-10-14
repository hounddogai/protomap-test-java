package com.acme.finance.regreport.submission.exception;

import java.util.List;

/** A rule a adaptive submission window must pass. Check returns its problems, or none. */
public interface AdaptiveSubmissionWindowRule {
    List<String> check(AdaptiveSubmissionWindow item);
}
