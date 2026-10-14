package com.acme.finance.regreport.submission.request;

import java.util.List;

/** A rule a manual submission exception must pass. Check returns its problems, or none. */
public interface ManualSubmissionExceptionRule {
    List<String> check(ManualSubmissionException item);
}
