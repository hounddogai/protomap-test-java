package com.acme.finance.taxops.filing.filingmanifest;

import java.util.List;

/** A rule a filing assignment must pass. Check returns its problems, or none. */
public interface FilingAssignmentRule {
    List<String> check(FilingAssignment item);
}
