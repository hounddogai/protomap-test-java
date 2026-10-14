package com.acme.finance.taxops.taxreturn.plan;

import java.util.List;

/** A rule a pending tax return record must pass. Check returns its problems, or none. */
public interface PendingTaxReturnRecordRule {
    List<String> check(PendingTaxReturnRecord item);
}
