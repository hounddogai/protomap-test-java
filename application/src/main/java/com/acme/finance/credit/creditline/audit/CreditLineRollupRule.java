package com.acme.finance.credit.creditline.audit;

import java.util.List;

/** A rule a credit line rollup must pass. Check returns its problems, or none. */
public interface CreditLineRollupRule {
    List<String> check(CreditLineRollup item);
}
