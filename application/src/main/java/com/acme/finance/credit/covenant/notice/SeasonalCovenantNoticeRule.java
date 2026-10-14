package com.acme.finance.credit.covenant.notice;

import java.util.List;

/** A rule a seasonal covenant notice must pass. Check returns its problems, or none. */
public interface SeasonalCovenantNoticeRule {
    List<String> check(SeasonalCovenantNotice item);
}
