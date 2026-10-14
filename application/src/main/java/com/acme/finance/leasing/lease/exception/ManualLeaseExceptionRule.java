package com.acme.finance.leasing.lease.exception;

import java.util.List;

/** A rule a manual lease exception must pass. Check returns its problems, or none. */
public interface ManualLeaseExceptionRule {
    List<String> check(ManualLeaseException item);
}
