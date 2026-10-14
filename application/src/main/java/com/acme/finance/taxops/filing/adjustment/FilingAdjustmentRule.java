package com.acme.finance.taxops.filing.adjustment;

import java.util.List;

/** A rule a filing adjustment must pass. Check returns its problems, or none. */
public interface FilingAdjustmentRule {
    List<String> check(FilingAdjustment item);
}
