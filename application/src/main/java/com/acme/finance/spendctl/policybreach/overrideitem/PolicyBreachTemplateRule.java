package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.List;

/** A rule a policy breach template must pass. Check returns its problems, or none. */
public interface PolicyBreachTemplateRule {
    List<String> check(PolicyBreachTemplate item);
}
