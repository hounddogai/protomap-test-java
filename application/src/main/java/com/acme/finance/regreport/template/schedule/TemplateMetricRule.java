package com.acme.finance.regreport.template.schedule;

import java.util.List;

/** A rule a template metric must pass. Check returns its problems, or none. */
public interface TemplateMetricRule {
    List<String> check(TemplateMetric item);
}
