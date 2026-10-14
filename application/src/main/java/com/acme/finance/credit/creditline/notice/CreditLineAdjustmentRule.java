package com.acme.finance.credit.creditline.notice;

import java.util.List;

/** A rule a credit line adjustment must pass. Check returns its problems, or none. */
public interface CreditLineAdjustmentRule {
    List<String> check(CreditLineAdjustment item);
}
