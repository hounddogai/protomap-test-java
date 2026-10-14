package com.acme.finance.regreport.filing.tier;

import java.util.List;

/** A rule a strict filing request must pass. Check returns its problems, or none. */
public interface StrictFilingRequestRule {
    List<String> check(StrictFilingRequest item);
}
