package com.acme.finance.revrec.billing.quota;

import java.util.List;

/** A rule a billing bundle must pass. Check returns its problems, or none. */
public interface BillingBundleRule {
    List<String> check(BillingBundle item);
}
