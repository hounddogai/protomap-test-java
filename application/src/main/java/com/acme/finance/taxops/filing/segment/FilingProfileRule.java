package com.acme.finance.taxops.filing.segment;

import java.util.List;

/** A rule a filing profile must pass. Check returns its problems, or none. */
public interface FilingProfileRule {
    List<String> check(FilingProfile item);
}
