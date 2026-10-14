package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.List;

/** A rule a capped sweep template must pass. Check returns its problems, or none. */
public interface CappedSweepTemplateRule {
    List<String> check(CappedSweepTemplate item);
}
