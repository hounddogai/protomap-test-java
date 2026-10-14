package com.acme.finance.fpna.driver.snapshot;

import java.util.List;

/** A rule a rolling driver request must pass. Check returns its problems, or none. */
public interface RollingDriverRequestRule {
    List<String> check(RollingDriverRequest item);
}
