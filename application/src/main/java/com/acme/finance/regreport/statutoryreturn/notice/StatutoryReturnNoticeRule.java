package com.acme.finance.regreport.statutoryreturn.notice;

import java.util.List;

/** A rule a statutory return notice must pass. Check returns its problems, or none. */
public interface StatutoryReturnNoticeRule {
    List<String> check(StatutoryReturnNotice item);
}
