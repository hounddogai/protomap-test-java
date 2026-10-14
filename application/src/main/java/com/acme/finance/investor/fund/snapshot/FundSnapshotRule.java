package com.acme.finance.investor.fund.snapshot;

import java.util.List;

/** A rule a fund snapshot must pass. Check returns its problems, or none. */
public interface FundSnapshotRule {
    List<String> check(FundSnapshot item);
}
