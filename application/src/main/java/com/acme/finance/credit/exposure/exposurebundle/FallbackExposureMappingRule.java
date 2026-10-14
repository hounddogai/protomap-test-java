package com.acme.finance.credit.exposure.exposurebundle;

import java.util.List;

/** A rule a fallback exposure mapping must pass. Check returns its problems, or none. */
public interface FallbackExposureMappingRule {
    List<String> check(FallbackExposureMapping item);
}
