package com.acme.finance.fpna.driver.quota;

import java.util.List;

/** A rule a driver quota must pass. Check returns its problems, or none. */
public interface DriverQuotaRule {
    List<String> check(DriverQuota item);
}
