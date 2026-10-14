package com.acme.finance.credit.covenant.claim;

import java.util.List;

/** A rule a covenant bundle must pass. Check returns its problems, or none. */
public interface CovenantBundleRule {
    List<String> check(CovenantBundle item);
}
