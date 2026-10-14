package com.acme.finance.leasing.lease.exception;

import java.util.List;

/** A rule a lease exception must pass. Check returns its problems, or none. */
public interface LeaseExceptionRule {
    List<String> check(LeaseException item);
}
