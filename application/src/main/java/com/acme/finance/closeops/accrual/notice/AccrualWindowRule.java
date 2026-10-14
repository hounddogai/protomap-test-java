package com.acme.finance.closeops.accrual.notice;

import java.util.List;

/** A rule a accrual window must pass. Check returns its problems, or none. */
public interface AccrualWindowRule {
    List<String> check(AccrualWindow item);
}
