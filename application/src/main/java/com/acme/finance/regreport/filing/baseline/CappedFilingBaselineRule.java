package com.acme.finance.regreport.filing.baseline;

import java.util.List;

/** A rule a capped filing baseline must pass. Check returns its problems, or none. */
public interface CappedFilingBaselineRule {
    List<String> check(CappedFilingBaseline item);
}
