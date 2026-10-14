package com.acme.finance.investor.capitalcall.metric;

import java.util.List;

/** A rule a pending capital call override must pass. Check returns its problems, or none. */
public interface PendingCapitalCallOverrideRule {
    List<String> check(PendingCapitalCallOverride item);
}
