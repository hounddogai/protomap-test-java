package com.acme.finance.regreport.template.rule;

import java.util.List;

/** A rule a template rule must pass. Check returns its problems, or none. */
public interface TemplateRuleRule {
    List<String> check(TemplateRule item);
}
