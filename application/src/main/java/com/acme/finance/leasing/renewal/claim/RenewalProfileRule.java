package com.acme.finance.leasing.renewal.claim;

import java.util.List;

/** A rule a renewal profile must pass. Check returns its problems, or none. */
public interface RenewalProfileRule {
    List<String> check(RenewalProfile item);
}
