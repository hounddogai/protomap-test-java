package com.acme.finance.credit.covenant.covenantrecord;

import java.util.List;

/** A rule a covenant adjustment must pass. Check returns its problems, or none. */
public interface CovenantAdjustmentRule {
    List<String> check(CovenantAdjustment item);
}
