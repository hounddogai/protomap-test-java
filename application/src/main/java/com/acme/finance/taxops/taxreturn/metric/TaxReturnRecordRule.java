package com.acme.finance.taxops.taxreturn.metric;

import java.util.List;

/** A rule a tax return record must pass. Check returns its problems, or none. */
public interface TaxReturnRecordRule {
    List<String> check(TaxReturnRecord item);
}
