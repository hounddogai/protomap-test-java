package com.acme.finance.closeops.accrual.digest;

import java.util.List;

/** A rule a lenient accrual digest must pass. Check returns its problems, or none. */
public interface LenientAccrualDigestRule {
    List<String> check(LenientAccrualDigest item);
}
