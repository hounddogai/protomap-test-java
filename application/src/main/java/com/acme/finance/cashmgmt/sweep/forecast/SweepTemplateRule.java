package com.acme.finance.cashmgmt.sweep.forecast;

import java.util.List;

/** A rule a sweep template must pass. Check returns its problems, or none. */
public interface SweepTemplateRule {
    List<String> check(SweepTemplate item);
}
