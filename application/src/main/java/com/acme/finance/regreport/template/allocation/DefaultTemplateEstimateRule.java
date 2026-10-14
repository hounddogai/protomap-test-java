package com.acme.finance.regreport.template.allocation;

import java.util.List;

/** A rule a default template estimate must pass. Check returns its problems, or none. */
public interface DefaultTemplateEstimateRule {
    List<String> check(DefaultTemplateEstimate item);
}
