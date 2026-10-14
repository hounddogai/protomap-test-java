package com.acme.finance.leasing.renewal.variance;

import java.util.List;

/** A rule a renewal request must pass. Check returns its problems, or none. */
public interface RenewalRequestRule {
    List<String> check(RenewalRequest item);
}
