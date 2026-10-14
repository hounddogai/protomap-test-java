package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.List;

/** A rule a renewal bundle must pass. Check returns its problems, or none. */
public interface RenewalBundleRule {
    List<String> check(RenewalBundle item);
}
