package com.acme.finance.credit.covenant.rule;

import java.util.List;

/** A rule a covenant entry must pass. Check returns its problems, or none. */
public interface CovenantEntryRule {
    List<String> check(CovenantEntry item);
}
