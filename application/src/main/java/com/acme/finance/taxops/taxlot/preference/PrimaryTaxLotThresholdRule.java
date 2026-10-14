package com.acme.finance.taxops.taxlot.preference;

import java.util.List;

/** A rule a primary tax lot threshold must pass. Check returns its problems, or none. */
public interface PrimaryTaxLotThresholdRule {
    List<String> check(PrimaryTaxLotThreshold item);
}
