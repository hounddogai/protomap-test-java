package com.acme.finance.credit.covenant.target;

import java.util.List;

/** A rule a covenant target must pass. Check returns its problems, or none. */
public interface CovenantTargetRule {
    List<String> check(CovenantTarget item);
}
