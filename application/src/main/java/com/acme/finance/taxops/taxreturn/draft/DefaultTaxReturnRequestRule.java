package com.acme.finance.taxops.taxreturn.draft;

import java.util.List;

/** A rule a default tax return request must pass. Check returns its problems, or none. */
public interface DefaultTaxReturnRequestRule {
    List<String> check(DefaultTaxReturnRequest item);
}
