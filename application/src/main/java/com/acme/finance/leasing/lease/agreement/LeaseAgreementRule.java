package com.acme.finance.leasing.lease.agreement;

import java.util.List;

/** A rule a lease agreement must pass. Check returns its problems, or none. */
public interface LeaseAgreementRule {
    List<String> check(LeaseAgreement item);
}
