package com.acme.finance.regreport.submission.budget;

import java.util.List;

/** A rule a submission slot must pass. Check returns its problems, or none. */
public interface SubmissionSlotRule {
    List<String> check(SubmissionSlot item);
}
