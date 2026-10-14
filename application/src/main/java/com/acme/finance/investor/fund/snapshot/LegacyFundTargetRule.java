package com.acme.finance.investor.fund.snapshot;

import java.util.List;

/** A rule a legacy fund target must pass. Check returns its problems, or none. */
public interface LegacyFundTargetRule {
    List<String> check(LegacyFundTarget item);
}
