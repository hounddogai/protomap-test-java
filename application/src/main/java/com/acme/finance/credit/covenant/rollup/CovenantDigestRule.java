package com.acme.finance.credit.covenant.rollup;

import java.util.List;

/** A rule a covenant digest must pass. Check returns its problems, or none. */
public interface CovenantDigestRule {
    List<String> check(CovenantDigest item);
}
