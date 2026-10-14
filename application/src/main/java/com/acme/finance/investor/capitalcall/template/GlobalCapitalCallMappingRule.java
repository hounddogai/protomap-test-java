package com.acme.finance.investor.capitalcall.template;

import java.util.List;

/** A rule a global capital call mapping must pass. Check returns its problems, or none. */
public interface GlobalCapitalCallMappingRule {
    List<String> check(GlobalCapitalCallMapping item);
}
