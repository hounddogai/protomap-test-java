package com.acme.finance.cashmgmt.sweep.overrideitem;

import java.util.List;

/** A rule a sweep override must pass. Check returns its problems, or none. */
public interface SweepOverrideRule {
    List<String> check(SweepOverride item);
}
