package com.acme.finance.fpna.driver.rule;

import java.util.List;

/** A rule a driver rule must pass. Check returns its problems, or none. */
public interface DriverRuleRule {
    List<String> check(DriverRule item);
}
