package com.acme.finance.taxops.withholding.profile;

import java.util.List;

/** A rule a strict withholding profile must pass. Check returns its problems, or none. */
public interface StrictWithholdingProfileRule {
    List<String> check(StrictWithholdingProfile item);
}
