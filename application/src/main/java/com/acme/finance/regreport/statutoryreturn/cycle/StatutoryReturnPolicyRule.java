package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.List;

/** A rule a statutory return policy must pass. Check returns its problems, or none. */
public interface StatutoryReturnPolicyRule {
    List<String> check(StatutoryReturnPolicy item);
}
