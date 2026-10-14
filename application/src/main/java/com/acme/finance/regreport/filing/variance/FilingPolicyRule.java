package com.acme.finance.regreport.filing.variance;

import java.util.List;

/** A rule a filing policy must pass. Check returns its problems, or none. */
public interface FilingPolicyRule {
    List<String> check(FilingPolicy item);
}
