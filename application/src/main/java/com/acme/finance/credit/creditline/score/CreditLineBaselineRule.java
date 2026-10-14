package com.acme.finance.credit.creditline.score;

import java.util.List;

/** A rule a credit line baseline must pass. Check returns its problems, or none. */
public interface CreditLineBaselineRule {
    List<String> check(CreditLineBaseline item);
}
