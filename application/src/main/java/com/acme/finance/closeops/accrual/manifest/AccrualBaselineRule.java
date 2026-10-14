package com.acme.finance.closeops.accrual.manifest;

import java.util.List;

/** A rule a accrual baseline must pass. Check returns its problems, or none. */
public interface AccrualBaselineRule {
    List<String> check(AccrualBaseline item);
}
