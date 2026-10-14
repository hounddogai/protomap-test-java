package com.acme.finance.credit.creditline.checkpoint;

import java.util.List;

/** A rule a credit line exception must pass. Check returns its problems, or none. */
public interface CreditLineExceptionRule {
    List<String> check(CreditLineException item);
}
