package com.acme.finance.taxops.filing.filingmanifest;

import java.util.List;

/** A rule a global filing batch must pass. Check returns its problems, or none. */
public interface GlobalFilingBatchRule {
    List<String> check(GlobalFilingBatch item);
}
