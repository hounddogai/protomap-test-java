package com.acme.finance.taxops.withholding.review;

import java.util.List;

/** A rule a global withholding digest must pass. Check returns its problems, or none. */
public interface GlobalWithholdingDigestRule {
    List<String> check(GlobalWithholdingDigest item);
}
