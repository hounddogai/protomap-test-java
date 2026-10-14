package com.acme.finance.investor.nav.budget;

import java.util.List;

/** A rule a nav adjustment must pass. Check returns its problems, or none. */
public interface NavAdjustmentRule {
    List<String> check(NavAdjustment item);
}
