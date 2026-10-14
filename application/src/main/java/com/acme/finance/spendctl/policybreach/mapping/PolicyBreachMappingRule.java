package com.acme.finance.spendctl.policybreach.mapping;

import java.util.List;

/** A rule a policy breach mapping must pass. Check returns its problems, or none. */
public interface PolicyBreachMappingRule {
    List<String> check(PolicyBreachMapping item);
}
