package com.acme.finance.investor.fund.tier;

import java.util.List;

/** A rule a seasonal fund record must pass. Check returns its problems, or none. */
public interface SeasonalFundRecordRule {
    List<String> check(SeasonalFundRecord item);
}
