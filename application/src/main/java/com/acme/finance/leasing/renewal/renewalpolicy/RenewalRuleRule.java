package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.List;

/** A rule a renewal rule must pass. Check returns its problems, or none. */
public interface RenewalRuleRule {
    List<String> check(RenewalRule item);
}
