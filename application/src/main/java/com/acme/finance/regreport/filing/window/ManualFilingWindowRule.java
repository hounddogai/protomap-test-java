package com.acme.finance.regreport.filing.window;

import java.util.List;

/** A rule a manual filing window must pass. Check returns its problems, or none. */
public interface ManualFilingWindowRule {
    List<String> check(ManualFilingWindow item);
}
