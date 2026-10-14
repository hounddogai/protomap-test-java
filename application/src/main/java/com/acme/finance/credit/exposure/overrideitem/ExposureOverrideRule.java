package com.acme.finance.credit.exposure.overrideitem;

import java.util.List;

/** A rule a exposure override must pass. Check returns its problems, or none. */
public interface ExposureOverrideRule {
    List<String> check(ExposureOverride item);
}
