package com.acme.finance.taxops.provision.summary;

import java.util.List;

/** A rule a lenient provision cycle must pass. Check returns its problems, or none. */
public interface LenientProvisionCycleRule {
    List<String> check(LenientProvisionCycle item);
}
