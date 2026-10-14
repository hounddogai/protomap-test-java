package com.acme.finance.credit.creditline.score;

import java.util.List;

/** A rule a credit line tier must pass. Check returns its problems, or none. */
public interface CreditLineTierRule {
    List<String> check(CreditLineTier item);
}
