package com.acme.finance.credit.exposure.budget;

import java.util.List;

/** A rule a exposure request must pass. Check returns its problems, or none. */
public interface ExposureRequestRule {
    List<String> check(ExposureRequest item);
}
