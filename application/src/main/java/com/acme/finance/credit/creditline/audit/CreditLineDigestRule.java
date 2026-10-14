package com.acme.finance.credit.creditline.audit;

import java.util.List;

/** A rule a credit line digest must pass. Check returns its problems, or none. */
public interface CreditLineDigestRule {
    List<String> check(CreditLineDigest item);
}
