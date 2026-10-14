package com.acme.finance.investor.capitalcall.forecast;

import java.util.List;

/** A rule a capital call override must pass. Check returns its problems, or none. */
public interface CapitalCallOverrideRule {
    List<String> check(CapitalCallOverride item);
}
