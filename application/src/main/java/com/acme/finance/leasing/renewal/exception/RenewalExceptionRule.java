package com.acme.finance.leasing.renewal.exception;

import java.util.List;

/** A rule a renewal exception must pass. Check returns its problems, or none. */
public interface RenewalExceptionRule {
    List<String> check(RenewalException item);
}
