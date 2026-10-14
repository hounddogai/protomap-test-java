package com.acme.finance.leasing.renewal.window;

import java.util.List;

/** A rule a renewal window must pass. Check returns its problems, or none. */
public interface RenewalWindowRule {
    List<String> check(RenewalWindow item);
}
