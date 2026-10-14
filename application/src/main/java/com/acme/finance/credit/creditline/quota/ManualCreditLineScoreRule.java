package com.acme.finance.credit.creditline.quota;

import java.util.List;

/** A rule a manual credit line score must pass. Check returns its problems, or none. */
public interface ManualCreditLineScoreRule {
    List<String> check(ManualCreditLineScore item);
}
