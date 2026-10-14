package com.acme.finance.regreport.template.schedule;

import java.util.List;

/** A rule a default template metric must pass. Check returns its problems, or none. */
public interface DefaultTemplateMetricRule {
    List<String> check(DefaultTemplateMetric item);
}
