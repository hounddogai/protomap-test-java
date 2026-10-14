package com.acme.finance.credit.exposure.group;

import java.util.List;

/** A rule a exposure mapping must pass. Check returns its problems, or none. */
public interface ExposureMappingRule {
    List<String> check(ExposureMapping item);
}
