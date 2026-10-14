package com.acme.finance.investor.fund.target;

import java.util.List;

/** A rule a fund target must pass. Check returns its problems, or none. */
public interface FundTargetRule {
    List<String> check(FundTarget item);
}
