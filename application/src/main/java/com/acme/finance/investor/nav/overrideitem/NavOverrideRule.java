package com.acme.finance.investor.nav.overrideitem;

import java.util.List;

/** A rule a nav override must pass. Check returns its problems, or none. */
public interface NavOverrideRule {
    List<String> check(NavOverride item);
}
