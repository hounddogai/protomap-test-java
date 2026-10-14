package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.List;

/** A rule a legacy amortization record must pass. Check returns its problems, or none. */
public interface LegacyAmortizationRecordRule {
    List<String> check(LegacyAmortizationRecord item);
}
