package com.acme.finance.taxops.provision.summary;

import java.util.List;

/** A rule a global provision baseline must pass. Check returns its problems, or none. */
public interface GlobalProvisionBaselineRule {
    List<String> check(GlobalProvisionBaseline item);
}
