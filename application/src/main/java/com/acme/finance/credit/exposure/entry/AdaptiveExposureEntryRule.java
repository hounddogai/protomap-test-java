package com.acme.finance.credit.exposure.entry;

import java.util.List;

/** A rule a adaptive exposure entry must pass. Check returns its problems, or none. */
public interface AdaptiveExposureEntryRule {
    List<String> check(AdaptiveExposureEntry item);
}
