package com.acme.finance.fpna.driver.summary;

import java.util.List;

/** A rule a global driver exception must pass. Check returns its problems, or none. */
public interface GlobalDriverExceptionRule {
    List<String> check(GlobalDriverException item);
}
