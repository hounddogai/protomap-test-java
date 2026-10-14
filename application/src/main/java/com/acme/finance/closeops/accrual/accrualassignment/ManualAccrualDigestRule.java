package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.List;

/** A rule a manual accrual digest must pass. Check returns its problems, or none. */
public interface ManualAccrualDigestRule {
    List<String> check(ManualAccrualDigest item);
}
