package com.acme.finance.investor.nav.window;

import java.util.List;

/** A rule a rolling nav window must pass. Check returns its problems, or none. */
public interface RollingNavWindowRule {
    List<String> check(RollingNavWindow item);
}
