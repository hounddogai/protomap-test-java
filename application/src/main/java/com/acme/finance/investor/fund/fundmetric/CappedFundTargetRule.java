package com.acme.finance.investor.fund.fundmetric;

import java.util.List;

/** A rule a capped fund target must pass. Check returns its problems, or none. */
public interface CappedFundTargetRule {
    List<String> check(CappedFundTarget item);
}
