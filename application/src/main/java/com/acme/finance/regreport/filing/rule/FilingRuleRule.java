package com.acme.finance.regreport.filing.rule;

import java.util.List;

/** A rule a filing rule must pass. Check returns its problems, or none. */
public interface FilingRuleRule {
    List<String> check(FilingRule item);
}
