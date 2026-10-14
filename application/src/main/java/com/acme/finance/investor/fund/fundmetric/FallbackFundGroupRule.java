package com.acme.finance.investor.fund.fundmetric;

import java.util.List;

/** A rule a fallback fund group must pass. Check returns its problems, or none. */
public interface FallbackFundGroupRule {
    List<String> check(FallbackFundGroup item);
}
