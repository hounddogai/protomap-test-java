package com.acme.finance.fpna.driver.request;

import java.util.List;

/** A rule a global driver notice must pass. Check returns its problems, or none. */
public interface GlobalDriverNoticeRule {
    List<String> check(GlobalDriverNotice item);
}
