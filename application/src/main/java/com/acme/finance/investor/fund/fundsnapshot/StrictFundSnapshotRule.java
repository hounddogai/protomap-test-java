package com.acme.finance.investor.fund.fundsnapshot;

import java.util.List;

/** A rule a strict fund snapshot must pass. Check returns its problems, or none. */
public interface StrictFundSnapshotRule {
    List<String> check(StrictFundSnapshot item);
}
