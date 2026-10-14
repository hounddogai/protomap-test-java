package com.acme.finance.taxops.taxreturn.draft;

import java.util.List;

/** A rule a tax return exception must pass. Check returns its problems, or none. */
public interface TaxReturnExceptionRule {
    List<String> check(TaxReturnException item);
}
