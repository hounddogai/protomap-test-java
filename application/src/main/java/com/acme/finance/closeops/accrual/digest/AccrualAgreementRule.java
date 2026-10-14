package com.acme.finance.closeops.accrual.digest;

import java.util.List;

/** A rule a accrual agreement must pass. Check returns its problems, or none. */
public interface AccrualAgreementRule {
    List<String> check(AccrualAgreement item);
}
