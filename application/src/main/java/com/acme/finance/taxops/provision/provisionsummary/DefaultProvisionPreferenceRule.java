package com.acme.finance.taxops.provision.provisionsummary;

import java.util.List;

/** A rule a default provision preference must pass. Check returns its problems, or none. */
public interface DefaultProvisionPreferenceRule {
    List<String> check(DefaultProvisionPreference item);
}
