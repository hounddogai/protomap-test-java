package com.acme.finance.taxops.taxlot.bundle;

import java.util.List;

/** A rule a tax lot bundle must pass. Check returns its problems, or none. */
public interface TaxLotBundleRule {
    List<String> check(TaxLotBundle item);
}
