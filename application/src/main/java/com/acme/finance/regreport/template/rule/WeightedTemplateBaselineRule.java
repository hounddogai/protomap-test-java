package com.acme.finance.regreport.template.rule;

import java.util.List;

/** A rule a weighted template baseline must pass. Check returns its problems, or none. */
public interface WeightedTemplateBaselineRule {
    List<String> check(WeightedTemplateBaseline item);
}
