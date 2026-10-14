package com.acme.finance.taxops.taxlot.allocation;

import java.util.List;

/** A rule a tax lot summary must pass. Check returns its problems, or none. */
public interface TaxLotSummaryRule {
    List<String> check(TaxLotSummary item);
}
