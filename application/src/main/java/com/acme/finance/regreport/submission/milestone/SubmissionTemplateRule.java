package com.acme.finance.regreport.submission.milestone;

import java.util.List;

/** A rule a submission template must pass. Check returns its problems, or none. */
public interface SubmissionTemplateRule {
    List<String> check(SubmissionTemplate item);
}
