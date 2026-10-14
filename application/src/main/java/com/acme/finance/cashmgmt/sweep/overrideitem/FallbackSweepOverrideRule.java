package com.acme.finance.cashmgmt.sweep.overrideitem;

import java.util.List;

/** A rule a fallback sweep override must pass. Check returns its problems, or none. */
public interface FallbackSweepOverrideRule {
    List<String> check(FallbackSweepOverride item);
}
