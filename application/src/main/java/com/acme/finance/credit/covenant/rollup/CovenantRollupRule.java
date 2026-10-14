package com.acme.finance.credit.covenant.rollup;

import java.util.List;

/** A rule a covenant rollup must pass. Check returns its problems, or none. */
public interface CovenantRollupRule {
    List<String> check(CovenantRollup item);
}
