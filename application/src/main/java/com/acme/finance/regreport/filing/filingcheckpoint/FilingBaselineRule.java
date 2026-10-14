package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.List;

/** A rule a filing baseline must pass. Check returns its problems, or none. */
public interface FilingBaselineRule {
    List<String> check(FilingBaseline item);
}
