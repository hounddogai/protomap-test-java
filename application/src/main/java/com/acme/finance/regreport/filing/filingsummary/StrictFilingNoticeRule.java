package com.acme.finance.regreport.filing.filingsummary;

import java.util.List;

/** A rule a strict filing notice must pass. Check returns its problems, or none. */
public interface StrictFilingNoticeRule {
    List<String> check(StrictFilingNotice item);
}
