package com.acme.finance.investor.fund.summary;

import java.util.List;

/** A rule a fund window must pass. Check returns its problems, or none. */
public interface FundWindowRule {
    List<String> check(FundWindow item);
}
