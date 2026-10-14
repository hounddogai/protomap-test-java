package com.acme.finance.regreport.filing.score;

import java.util.List;

/** A rule a filing notice must pass. Check returns its problems, or none. */
public interface FilingNoticeRule {
    List<String> check(FilingNotice item);
}
