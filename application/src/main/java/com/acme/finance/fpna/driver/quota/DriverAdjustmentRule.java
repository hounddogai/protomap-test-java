package com.acme.finance.fpna.driver.quota;

import java.util.List;

/** A rule a driver adjustment must pass. Check returns its problems, or none. */
public interface DriverAdjustmentRule {
    List<String> check(DriverAdjustment item);
}
