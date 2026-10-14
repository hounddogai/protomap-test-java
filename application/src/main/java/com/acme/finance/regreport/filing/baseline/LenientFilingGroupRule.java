package com.acme.finance.regreport.filing.baseline;

import java.util.List;

/** A rule a lenient filing group must pass. Check returns its problems, or none. */
public interface LenientFilingGroupRule {
    List<String> check(LenientFilingGroup item);
}
