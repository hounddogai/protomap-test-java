package com.acme.finance.spendctl.spendlimit.notice;

import java.util.List;

/** A rule a spend limit notice must pass. Check returns its problems, or none. */
public interface SpendLimitNoticeRule {
    List<String> check(SpendLimitNotice item);
}
