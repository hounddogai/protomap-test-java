package com.acme.finance.credit.exposure.threshold;

import java.util.List;

/** A rule a exposure notice must pass. Check returns its problems, or none. */
public interface ExposureNoticeRule {
    List<String> check(ExposureNotice item);
}
