package com.acme.finance.regreport.template.estimate;

import java.util.List;

/** A rule a adaptive template estimate must pass. Check returns its problems, or none. */
public interface AdaptiveTemplateEstimateRule {
    List<String> check(AdaptiveTemplateEstimate item);
}
