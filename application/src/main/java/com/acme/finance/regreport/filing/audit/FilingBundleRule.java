package com.acme.finance.regreport.filing.audit;

import java.util.List;

/** A rule a filing bundle must pass. Check returns its problems, or none. */
public interface FilingBundleRule {
    List<String> check(FilingBundle item);
}
