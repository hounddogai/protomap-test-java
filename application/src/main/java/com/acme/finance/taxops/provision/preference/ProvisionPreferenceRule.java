package com.acme.finance.taxops.provision.preference;

import java.util.List;

/** A rule a provision preference must pass. Check returns its problems, or none. */
public interface ProvisionPreferenceRule {
    List<String> check(ProvisionPreference item);
}
