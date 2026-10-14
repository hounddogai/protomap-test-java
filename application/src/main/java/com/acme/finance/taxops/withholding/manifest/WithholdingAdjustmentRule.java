package com.acme.finance.taxops.withholding.manifest;

import java.util.List;

/** A rule a withholding adjustment must pass. Check returns its problems, or none. */
public interface WithholdingAdjustmentRule {
    List<String> check(WithholdingAdjustment item);
}
