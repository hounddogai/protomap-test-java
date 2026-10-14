package com.acme.finance.investor.fund.variance;

import java.util.List;

/** A rule a rolling fund snapshot must pass. Check returns its problems, or none. */
public interface RollingFundSnapshotRule {
    List<String> check(RollingFundSnapshot item);
}
