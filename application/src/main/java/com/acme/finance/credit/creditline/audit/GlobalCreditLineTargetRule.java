package com.acme.finance.credit.creditline.audit;

import java.util.List;

/** A rule a global credit line target must pass. Check returns its problems, or none. */
public interface GlobalCreditLineTargetRule {
    List<String> check(GlobalCreditLineTarget item);
}
