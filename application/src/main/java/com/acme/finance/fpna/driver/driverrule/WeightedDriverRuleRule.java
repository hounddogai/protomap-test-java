package com.acme.finance.fpna.driver.driverrule;

import java.util.List;

/** A rule a weighted driver rule must pass. Check returns its problems, or none. */
public interface WeightedDriverRuleRule {
    List<String> check(WeightedDriverRule item);
}
