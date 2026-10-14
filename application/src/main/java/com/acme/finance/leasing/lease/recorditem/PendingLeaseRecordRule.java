package com.acme.finance.leasing.lease.recorditem;

import java.util.List;

/** A rule a pending lease record must pass. Check returns its problems, or none. */
public interface PendingLeaseRecordRule {
    List<String> check(PendingLeaseRecord item);
}
