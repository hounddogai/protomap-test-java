package com.acme.finance.cashmgmt.sweep.notice;

import java.util.List;

/** A rule a sweep notice must pass. Check returns its problems, or none. */
public interface SweepNoticeRule {
    List<String> check(SweepNotice item);
}
