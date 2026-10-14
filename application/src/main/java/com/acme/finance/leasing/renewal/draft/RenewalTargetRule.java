package com.acme.finance.leasing.renewal.draft;

import java.util.List;

/** A rule a renewal target must pass. Check returns its problems, or none. */
public interface RenewalTargetRule {
    List<String> check(RenewalTarget item);
}
