package com.acme.finance.fpna.driver.tier;

import java.util.List;

/** A rule a pending driver rule must pass. Check returns its problems, or none. */
public interface PendingDriverRuleRule {
    List<String> check(PendingDriverRule item);
}
