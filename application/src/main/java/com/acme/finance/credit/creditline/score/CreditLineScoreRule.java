package com.acme.finance.credit.creditline.score;

import java.util.List;

/** A rule a credit line score must pass. Check returns its problems, or none. */
public interface CreditLineScoreRule {
    List<String> check(CreditLineScore item);
}
