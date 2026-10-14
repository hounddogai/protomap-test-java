package com.acme.finance.credit.exposure.allocation;

import java.util.List;

/** A rule a exposure exception must pass. Check returns its problems, or none. */
public interface ExposureExceptionRule {
    List<String> check(ExposureException item);
}
