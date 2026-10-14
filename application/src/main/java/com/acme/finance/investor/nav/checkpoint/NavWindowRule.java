package com.acme.finance.investor.nav.checkpoint;

import java.util.List;

/** A rule a nav window must pass. Check returns its problems, or none. */
public interface NavWindowRule {
    List<String> check(NavWindow item);
}
