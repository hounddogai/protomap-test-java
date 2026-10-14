package com.acme.finance.taxops.taxreturn.policy;

import java.util.List;

/** A rule a tax return request must pass. Check returns its problems, or none. */
public interface TaxReturnRequestRule {
    List<String> check(TaxReturnRequest item);
}
