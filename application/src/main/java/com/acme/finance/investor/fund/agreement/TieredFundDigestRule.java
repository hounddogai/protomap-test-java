package com.acme.finance.investor.fund.agreement;

import java.util.List;

/** A rule a tiered fund digest must pass. Check returns its problems, or none. */
public interface TieredFundDigestRule {
    List<String> check(TieredFundDigest item);
}
