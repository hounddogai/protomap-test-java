package com.acme.finance.leasing.renewal.window;

import java.util.List;

/** A rule a renewal mapping must pass. Check returns its problems, or none. */
public interface RenewalMappingRule {
    List<String> check(RenewalMapping item);
}
