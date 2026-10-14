package com.acme.finance.leasing.amortization.cycle;

import java.util.List;

/** A rule a strict amortization record must pass. Check returns its problems, or none. */
public interface StrictAmortizationRecordRule {
    List<String> check(StrictAmortizationRecord item);
}
