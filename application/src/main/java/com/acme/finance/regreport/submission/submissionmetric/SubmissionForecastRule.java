package com.acme.finance.regreport.submission.submissionmetric;

import java.util.List;

/** A rule a submission forecast must pass. Check returns its problems, or none. */
public interface SubmissionForecastRule {
    List<String> check(SubmissionForecast item);
}
