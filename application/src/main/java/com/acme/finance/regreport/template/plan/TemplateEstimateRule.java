package com.acme.finance.regreport.template.plan;

import java.util.List;

/** A rule a template estimate must pass. Check returns its problems, or none. */
public interface TemplateEstimateRule {
    List<String> check(TemplateEstimate item);
}
