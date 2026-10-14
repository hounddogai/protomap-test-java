package com.acme.finance.regreport.filing.window;

import java.util.List;

/** A rule a global filing snapshot must pass. Check returns its problems, or none. */
public interface GlobalFilingSnapshotRule {
    List<String> check(GlobalFilingSnapshot item);
}
