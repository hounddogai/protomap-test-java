package com.acme.finance.taxops.taxreturn.draft;

import java.util.List;

/** A rule a batched tax return group must pass. Check returns its problems, or none. */
public interface BatchedTaxReturnGroupRule {
    List<String> check(BatchedTaxReturnGroup item);
}
