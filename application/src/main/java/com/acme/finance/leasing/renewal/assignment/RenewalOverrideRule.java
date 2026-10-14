package com.acme.finance.leasing.renewal.assignment;

import java.util.List;

/** A rule a renewal override must pass. Check returns its problems, or none. */
public interface RenewalOverrideRule {
    List<String> check(RenewalOverride item);
}
