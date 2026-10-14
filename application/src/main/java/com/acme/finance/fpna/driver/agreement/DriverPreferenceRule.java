package com.acme.finance.fpna.driver.agreement;

import java.util.List;

/** A rule a driver preference must pass. Check returns its problems, or none. */
public interface DriverPreferenceRule {
    List<String> check(DriverPreference item);
}
