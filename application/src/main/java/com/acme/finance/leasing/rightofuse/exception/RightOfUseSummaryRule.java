package com.acme.finance.leasing.rightofuse.exception;

import java.util.List;

/** A rule a right of use summary must pass. Check returns its problems, or none. */
public interface RightOfUseSummaryRule {
    List<String> check(RightOfUseSummary item);
}
