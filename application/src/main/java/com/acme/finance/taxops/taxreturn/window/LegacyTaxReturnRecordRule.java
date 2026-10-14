package com.acme.finance.taxops.taxreturn.window;

import java.util.List;

/** A rule a legacy tax return record must pass. Check returns its problems, or none. */
public interface LegacyTaxReturnRecordRule {
    List<String> check(LegacyTaxReturnRecord item);
}
