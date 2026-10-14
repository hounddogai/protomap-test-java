package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.List;

/** A rule a spend limit agreement must pass. Check returns its problems, or none. */
public interface SpendLimitAgreementRule {
    List<String> check(SpendLimitAgreement item);
}
