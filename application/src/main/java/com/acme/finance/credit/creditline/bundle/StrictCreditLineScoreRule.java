package com.acme.finance.credit.creditline.bundle;

import java.util.List;

/** A rule a strict credit line score must pass. Check returns its problems, or none. */
public interface StrictCreditLineScoreRule {
    List<String> check(StrictCreditLineScore item);
}
