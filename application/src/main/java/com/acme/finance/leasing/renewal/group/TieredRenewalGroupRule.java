package com.acme.finance.leasing.renewal.group;

import java.util.List;

/** A rule a tiered renewal group must pass. Check returns its problems, or none. */
public interface TieredRenewalGroupRule {
    List<String> check(TieredRenewalGroup item);
}
