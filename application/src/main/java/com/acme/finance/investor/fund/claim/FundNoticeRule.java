package com.acme.finance.investor.fund.claim;

import java.util.List;

/** A rule a fund notice must pass. Check returns its problems, or none. */
public interface FundNoticeRule {
    List<String> check(FundNotice item);
}
