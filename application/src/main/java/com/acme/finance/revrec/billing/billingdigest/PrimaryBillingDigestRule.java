package com.acme.finance.revrec.billing.billingdigest;

import java.util.List;

/** A rule a primary billing digest must pass. Check returns its problems, or none. */
public interface PrimaryBillingDigestRule {
    List<String> check(PrimaryBillingDigest item);
}
