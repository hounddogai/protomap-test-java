package com.acme.finance.fpna.driver.window;

import java.util.List;

/** A rule a strict driver window must pass. Check returns its problems, or none. */
public interface StrictDriverWindowRule {
    List<String> check(StrictDriverWindow item);
}
