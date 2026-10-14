package com.acme.finance.investor.nav.proposal;

import java.util.List;

/** A rule a weighted nav entry must pass. Check returns its problems, or none. */
public interface WeightedNavEntryRule {
    List<String> check(WeightedNavEntry item);
}
