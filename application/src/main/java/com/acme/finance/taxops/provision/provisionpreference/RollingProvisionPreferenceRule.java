package com.acme.finance.taxops.provision.provisionpreference;

import java.util.List;

/** A rule a rolling provision preference must pass. Check returns its problems, or none. */
public interface RollingProvisionPreferenceRule {
    List<String> check(RollingProvisionPreference item);
}
