package com.acme.finance.investor.nav.recorditem;

import java.util.List;

/** A rule a weighted nav exception must pass. Check returns its problems, or none. */
public interface WeightedNavExceptionRule {
    List<String> check(WeightedNavException item);
}
