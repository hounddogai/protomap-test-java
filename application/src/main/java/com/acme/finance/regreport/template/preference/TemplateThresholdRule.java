package com.acme.finance.regreport.template.preference;

import java.util.List;

/** A rule a template threshold must pass. Check returns its problems, or none. */
public interface TemplateThresholdRule {
    List<String> check(TemplateThreshold item);
}
