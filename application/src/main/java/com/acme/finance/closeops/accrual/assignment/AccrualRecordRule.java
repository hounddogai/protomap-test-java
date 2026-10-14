package com.acme.finance.closeops.accrual.assignment;

import java.util.List;

/** A rule a accrual record must pass. Check returns its problems, or none. */
public interface AccrualRecordRule {
    List<String> check(AccrualRecord item);
}
