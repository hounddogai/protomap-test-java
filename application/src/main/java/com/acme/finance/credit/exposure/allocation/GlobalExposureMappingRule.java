package com.acme.finance.credit.exposure.allocation;

import java.util.List;

/** A rule a global exposure mapping must pass. Check returns its problems, or none. */
public interface GlobalExposureMappingRule {
    List<String> check(GlobalExposureMapping item);
}
