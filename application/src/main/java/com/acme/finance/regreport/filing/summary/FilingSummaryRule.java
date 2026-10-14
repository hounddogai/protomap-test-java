package com.acme.finance.regreport.filing.summary;

import java.util.List;

/** A rule a filing summary must pass. Check returns its problems, or none. */
public interface FilingSummaryRule {
    List<String> check(FilingSummary item);
}
