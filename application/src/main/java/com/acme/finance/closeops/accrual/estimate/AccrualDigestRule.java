package com.acme.finance.closeops.accrual.estimate;

import java.util.List;

/** A rule a accrual digest must pass. Check returns its problems, or none. */
public interface AccrualDigestRule {
    List<String> check(AccrualDigest item);
}
