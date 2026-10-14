package com.acme.finance.fpna.driver.window;

import java.util.List;

/** A rule a manual driver metric must pass. Check returns its problems, or none. */
public interface ManualDriverMetricRule {
    List<String> check(ManualDriverMetric item);
}
