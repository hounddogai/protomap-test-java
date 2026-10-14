package com.acme.finance.investor.fund.preference;

import java.util.List;

/** A rule a fund request must pass. Check returns its problems, or none. */
public interface FundRequestRule {
    List<String> check(FundRequest item);
}
