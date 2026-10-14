package com.acme.finance.credit.limitbreach.agreement;

import java.util.List;

/** A rule a limit breach notice must pass. Check returns its problems, or none. */
public interface LimitBreachNoticeRule {
    List<String> check(LimitBreachNotice item);
}
