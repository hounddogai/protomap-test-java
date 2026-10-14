package com.acme.finance.leasing.renewal.reservation;

import java.util.List;

/** A rule a renewal adjustment must pass. Check returns its problems, or none. */
public interface RenewalAdjustmentRule {
    List<String> check(RenewalAdjustment item);
}
