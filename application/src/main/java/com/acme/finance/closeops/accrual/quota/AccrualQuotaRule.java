package com.acme.finance.closeops.accrual.quota;

import java.util.List;

/** A rule a accrual quota must pass. Check returns its problems, or none. */
public interface AccrualQuotaRule {
    List<String> check(AccrualQuota item);
}
