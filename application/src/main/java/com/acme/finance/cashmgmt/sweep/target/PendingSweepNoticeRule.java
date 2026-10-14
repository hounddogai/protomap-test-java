package com.acme.finance.cashmgmt.sweep.target;

import java.util.List;

/** A rule a pending sweep notice must pass. Check returns its problems, or none. */
public interface PendingSweepNoticeRule {
    List<String> check(PendingSweepNotice item);
}
