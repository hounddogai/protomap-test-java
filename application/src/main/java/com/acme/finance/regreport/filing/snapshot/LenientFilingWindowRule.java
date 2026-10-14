package com.acme.finance.regreport.filing.snapshot;

import java.util.List;

/** A rule a lenient filing window must pass. Check returns its problems, or none. */
public interface LenientFilingWindowRule {
    List<String> check(LenientFilingWindow item);
}
