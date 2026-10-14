package com.acme.finance.regreport.template.rule;

import java.util.List;

/** A rule a template batch must pass. Check returns its problems, or none. */
public interface TemplateBatchRule {
    List<String> check(TemplateBatch item);
}
