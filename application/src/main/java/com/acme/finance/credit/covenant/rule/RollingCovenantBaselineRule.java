package com.acme.finance.credit.covenant.rule;

import java.util.List;

/** A rule a rolling covenant baseline must pass. Check returns its problems, or none. */
public interface RollingCovenantBaselineRule {
    List<String> check(RollingCovenantBaseline item);
}
