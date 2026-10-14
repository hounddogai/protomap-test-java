package com.acme.finance.investor.fund.agreement;

import java.util.List;

/** A rule a fund agreement must pass. Check returns its problems, or none. */
public interface FundAgreementRule {
    List<String> check(FundAgreement item);
}
