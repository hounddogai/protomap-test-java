package com.acme.finance.regreport.filing.baseline;

import java.util.List;

/** A rule a filing exception must pass. Check returns its problems, or none. */
public interface FilingExceptionRule {
    List<String> check(FilingException item);
}
