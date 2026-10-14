package com.acme.finance.leasing.renewal.claim;

import java.util.List;

/** A rule a renewal entry must pass. Check returns its problems, or none. */
public interface RenewalEntryRule {
    List<String> check(RenewalEntry item);
}
