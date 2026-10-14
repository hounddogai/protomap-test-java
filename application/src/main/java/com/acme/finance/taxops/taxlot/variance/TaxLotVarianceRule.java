package com.acme.finance.taxops.taxlot.variance;

import java.util.List;

/** A rule a tax lot variance must pass. Check returns its problems, or none. */
public interface TaxLotVarianceRule {
    List<String> check(TaxLotVariance item);
}
