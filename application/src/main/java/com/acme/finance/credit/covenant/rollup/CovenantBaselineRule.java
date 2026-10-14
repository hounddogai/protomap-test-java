package com.acme.finance.credit.covenant.rollup;

import java.util.List;

/** A rule a covenant baseline must pass. Check returns its problems, or none. */
public interface CovenantBaselineRule {
    List<String> check(CovenantBaseline item);
}
