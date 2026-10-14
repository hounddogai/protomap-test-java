package com.acme.finance.credit.creditline.quota;

import java.util.List;

/** A rule a credit line target must pass. Check returns its problems, or none. */
public interface CreditLineTargetRule {
    List<String> check(CreditLineTarget item);
}
