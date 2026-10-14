package com.acme.finance.investor.fund.proposal;

import java.util.List;

/** A rule a rolling fund window must pass. Check returns its problems, or none. */
public interface RollingFundWindowRule {
    List<String> check(RollingFundWindow item);
}
