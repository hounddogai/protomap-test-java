package com.acme.finance.closeops.accrual.estimate;

import java.util.List;

/** A rule a accrual bundle must pass. Check returns its problems, or none. */
public interface AccrualBundleRule {
    List<String> check(AccrualBundle item);
}
