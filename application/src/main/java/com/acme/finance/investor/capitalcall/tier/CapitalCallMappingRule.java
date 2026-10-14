package com.acme.finance.investor.capitalcall.tier;

import java.util.List;

/** A rule a capital call mapping must pass. Check returns its problems, or none. */
public interface CapitalCallMappingRule {
    List<String> check(CapitalCallMapping item);
}
