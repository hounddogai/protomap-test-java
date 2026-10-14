package com.acme.finance.taxops.taxlot.forecast;

import java.util.List;

/** A rule a tax lot baseline must pass. Check returns its problems, or none. */
public interface TaxLotBaselineRule {
    List<String> check(TaxLotBaseline item);
}
