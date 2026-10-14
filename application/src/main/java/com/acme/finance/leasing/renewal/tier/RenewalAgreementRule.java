package com.acme.finance.leasing.renewal.tier;

import java.util.List;

/** A rule a renewal agreement must pass. Check returns its problems, or none. */
public interface RenewalAgreementRule {
    List<String> check(RenewalAgreement item);
}
