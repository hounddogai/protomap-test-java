package com.acme.finance.regreport.template.schedule;

import java.util.List;

/** A rule a capped template metric must pass. Check returns its problems, or none. */
public interface CappedTemplateMetricRule {
    List<String> check(CappedTemplateMetric item);
}
