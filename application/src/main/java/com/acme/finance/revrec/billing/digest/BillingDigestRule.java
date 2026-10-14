package com.acme.finance.revrec.billing.digest;

import java.util.List;

/** A rule a billing digest must pass. Check returns its problems, or none. */
public interface BillingDigestRule {
    List<String> check(BillingDigest item);
}
