package com.acme.finance.credit.creditline.plan;

import java.util.List;

/** A rule a credit line profile must pass. Check returns its problems, or none. */
public interface CreditLineProfileRule {
    List<String> check(CreditLineProfile item);
}
