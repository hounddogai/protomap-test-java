package com.acme.finance.investor.fund.mapping;

import java.util.List;

/** A rule a fund baseline must pass. Check returns its problems, or none. */
public interface FundBaselineRule {
    List<String> check(FundBaseline item);
}
