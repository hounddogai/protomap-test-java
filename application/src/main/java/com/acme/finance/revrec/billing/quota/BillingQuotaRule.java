package com.acme.finance.revrec.billing.quota;

import java.util.List;

/** A rule a billing quota must pass. Check returns its problems, or none. */
public interface BillingQuotaRule {
    List<String> check(BillingQuota item);
}
