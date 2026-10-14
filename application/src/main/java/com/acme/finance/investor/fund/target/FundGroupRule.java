package com.acme.finance.investor.fund.target;

import java.util.List;

/** A rule a fund group must pass. Check returns its problems, or none. */
public interface FundGroupRule {
    List<String> check(FundGroup item);
}
