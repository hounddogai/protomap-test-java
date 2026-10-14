package com.acme.finance.investor.nav.navoverride;

import java.util.List;

/** A rule a tiered nav override must pass. Check returns its problems, or none. */
public interface TieredNavOverrideRule {
    List<String> check(TieredNavOverride item);
}
