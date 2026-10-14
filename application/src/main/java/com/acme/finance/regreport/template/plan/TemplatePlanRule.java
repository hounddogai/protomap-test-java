package com.acme.finance.regreport.template.plan;

import java.util.List;

/** A rule a template plan must pass. Check returns its problems, or none. */
public interface TemplatePlanRule {
    List<String> check(TemplatePlan item);
}
