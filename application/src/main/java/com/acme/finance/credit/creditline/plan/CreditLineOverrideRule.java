package com.acme.finance.credit.creditline.plan;

import java.util.List;

/** A rule a credit line override must pass. Check returns its problems, or none. */
public interface CreditLineOverrideRule {
    List<String> check(CreditLineOverride item);
}
