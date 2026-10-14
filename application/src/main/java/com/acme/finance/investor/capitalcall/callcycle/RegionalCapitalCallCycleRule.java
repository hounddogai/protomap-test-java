package com.acme.finance.investor.capitalcall.callcycle;

import java.util.List;

/** A rule a regional capital call cycle must pass. Check returns its problems, or none. */
public interface RegionalCapitalCallCycleRule {
    List<String> check(RegionalCapitalCallCycle item);
}
