package com.acme.finance.credit.creditline.lineplan;

import java.util.List;

/** A rule a capped credit line override must pass. Check returns its problems, or none. */
public interface CappedCreditLineOverrideRule {
    List<String> check(CappedCreditLineOverride item);
}
