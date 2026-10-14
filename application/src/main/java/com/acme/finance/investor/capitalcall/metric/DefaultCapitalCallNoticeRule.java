package com.acme.finance.investor.capitalcall.metric;

import java.util.List;

/** A rule a default capital call notice must pass. Check returns its problems, or none. */
public interface DefaultCapitalCallNoticeRule {
    List<String> check(DefaultCapitalCallNotice item);
}
