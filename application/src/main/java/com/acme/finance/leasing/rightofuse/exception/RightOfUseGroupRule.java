package com.acme.finance.leasing.rightofuse.exception;

import java.util.List;

/** A rule a right of use group must pass. Check returns its problems, or none. */
public interface RightOfUseGroupRule {
    List<String> check(RightOfUseGroup item);
}
