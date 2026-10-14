package com.acme.finance.regreport.filing.filingbaseline;

import java.util.List;

/** A rule a rolling filing baseline must pass. Check returns its problems, or none. */
public interface RollingFilingBaselineRule {
    List<String> check(RollingFilingBaseline item);
}
