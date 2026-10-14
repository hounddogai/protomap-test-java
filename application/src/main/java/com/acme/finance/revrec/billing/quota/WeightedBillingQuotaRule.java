package com.acme.finance.revrec.billing.quota;

import java.util.List;

/** A rule a weighted billing quota must pass. Check returns its problems, or none. */
public interface WeightedBillingQuotaRule {
    List<String> check(WeightedBillingQuota item);
}
