package com.acme.finance.credit.exposure.exposurebundle;

import java.util.List;

/** A rule a exposure profile must pass. Check returns its problems, or none. */
public interface ExposureProfileRule {
    List<String> check(ExposureProfile item);
}
