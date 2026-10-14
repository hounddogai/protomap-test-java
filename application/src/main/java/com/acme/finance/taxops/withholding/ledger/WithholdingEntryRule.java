package com.acme.finance.taxops.withholding.ledger;

import java.util.List;

/** A rule a withholding entry must pass. Check returns its problems, or none. */
public interface WithholdingEntryRule {
    List<String> check(WithholdingEntry item);
}
