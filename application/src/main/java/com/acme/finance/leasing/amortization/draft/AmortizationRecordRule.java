package com.acme.finance.leasing.amortization.draft;

import java.util.List;

/** A rule a amortization record must pass. Check returns its problems, or none. */
public interface AmortizationRecordRule {
    List<String> check(AmortizationRecord item);
}
