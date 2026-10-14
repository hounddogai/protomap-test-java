package com.acme.finance.credit.covenant.covenantrecord;

import java.util.List;

/** A rule a covenant summary must pass. Check returns its problems, or none. */
public interface CovenantSummaryRule {
    List<String> check(CovenantSummary item);
}
