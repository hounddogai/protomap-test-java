package com.acme.finance.investor.capitalcall.manifest;

import java.util.List;

/** A rule a capital call target must pass. Check returns its problems, or none. */
public interface CapitalCallTargetRule {
    List<String> check(CapitalCallTarget item);
}
