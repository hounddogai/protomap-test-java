package com.acme.finance.regreport.filing.checkpoint;

import java.util.List;

/** A rule a filing window must pass. Check returns its problems, or none. */
public interface FilingWindowRule {
    List<String> check(FilingWindow item);
}
