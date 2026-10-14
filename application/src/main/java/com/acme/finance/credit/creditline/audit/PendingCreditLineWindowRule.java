package com.acme.finance.credit.creditline.audit;

import java.util.List;

/** A rule a pending credit line window must pass. Check returns its problems, or none. */
public interface PendingCreditLineWindowRule {
    List<String> check(PendingCreditLineWindow item);
}
