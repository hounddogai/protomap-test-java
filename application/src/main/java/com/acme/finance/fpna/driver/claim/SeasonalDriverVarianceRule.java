package com.acme.finance.fpna.driver.claim;

import java.util.List;

/** A rule a seasonal driver variance must pass. Check returns its problems, or none. */
public interface SeasonalDriverVarianceRule {
    List<String> check(SeasonalDriverVariance item);
}
