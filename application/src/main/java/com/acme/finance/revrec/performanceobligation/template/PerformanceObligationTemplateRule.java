package com.acme.finance.revrec.performanceobligation.template;

import java.util.List;

/** A rule a performance obligation template must pass. Check returns its problems, or none. */
public interface PerformanceObligationTemplateRule {
    List<String> check(PerformanceObligationTemplate item);
}
