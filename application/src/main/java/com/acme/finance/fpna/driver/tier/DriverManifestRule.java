package com.acme.finance.fpna.driver.tier;

import java.util.List;

/** A rule a driver manifest must pass. Check returns its problems, or none. */
public interface DriverManifestRule {
    List<String> check(DriverManifest item);
}
