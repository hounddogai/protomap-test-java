package com.acme.finance.regreport.filing.summary;

import java.util.List;

/** A rule a filing rollup must pass. Check returns its problems, or none. */
public interface FilingRollupRule {
    List<String> check(FilingRollup item);
}
