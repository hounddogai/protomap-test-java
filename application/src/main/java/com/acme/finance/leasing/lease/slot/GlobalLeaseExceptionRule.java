package com.acme.finance.leasing.lease.slot;

import java.util.List;

/** A rule a global lease exception must pass. Check returns its problems, or none. */
public interface GlobalLeaseExceptionRule {
    List<String> check(GlobalLeaseException item);
}
