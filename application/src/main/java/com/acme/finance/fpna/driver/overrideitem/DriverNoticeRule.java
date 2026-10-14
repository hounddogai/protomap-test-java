package com.acme.finance.fpna.driver.overrideitem;

import java.util.List;

/** A rule a driver notice must pass. Check returns its problems, or none. */
public interface DriverNoticeRule {
    List<String> check(DriverNotice item);
}
