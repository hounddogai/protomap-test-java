package com.acme.finance.leasing.amortization.group;

import java.util.List;

/** A rule a amortization quota must pass. Check returns its problems, or none. */
public interface AmortizationQuotaRule {
    List<String> check(AmortizationQuota item);
}
