package com.acme.finance.leasing.renewal.tier;

import java.util.List;

/** A rule a renewal batch must pass. Check returns its problems, or none. */
public interface RenewalBatchRule {
    List<String> check(RenewalBatch item);
}
