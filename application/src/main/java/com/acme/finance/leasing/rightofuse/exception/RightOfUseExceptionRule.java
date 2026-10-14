package com.acme.finance.leasing.rightofuse.exception;

import java.util.List;

/** A rule a right of use exception must pass. Check returns its problems, or none. */
public interface RightOfUseExceptionRule {
    List<String> check(RightOfUseException item);
}
