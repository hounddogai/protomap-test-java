package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.List;

/** A rule a rolling tax return group must pass. Check returns its problems, or none. */
public interface RollingTaxReturnGroupRule {
    List<String> check(RollingTaxReturnGroup item);
}
