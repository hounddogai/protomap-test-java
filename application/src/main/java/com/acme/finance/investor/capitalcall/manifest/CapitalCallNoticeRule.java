package com.acme.finance.investor.capitalcall.manifest;

import java.util.List;

/** A rule a capital call notice must pass. Check returns its problems, or none. */
public interface CapitalCallNoticeRule {
    List<String> check(CapitalCallNotice item);
}
