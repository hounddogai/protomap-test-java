package com.acme.finance.credit.exposure.forecast;

import java.util.List;

/** A rule a exposure entry must pass. Check returns its problems, or none. */
public interface ExposureEntryRule {
    List<String> check(ExposureEntry item);
}
