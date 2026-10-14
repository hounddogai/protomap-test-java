package com.acme.finance.regreport.filing.estimate;

import java.util.List;

/** A rule a primary filing exception must pass. Check returns its problems, or none. */
public interface PrimaryFilingExceptionRule {
    List<String> check(PrimaryFilingException item);
}
