package com.acme.finance.investor.capitalcall.tier;

import java.util.List;

/** A rule a capital call template must pass. Check returns its problems, or none. */
public interface CapitalCallTemplateRule {
    List<String> check(CapitalCallTemplate item);
}
