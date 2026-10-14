package com.acme.finance.credit.covenant.cycle;

import java.util.List;

/** A rule a covenant notice must pass. Check returns its problems, or none. */
public interface CovenantNoticeRule {
    List<String> check(CovenantNotice item);
}
