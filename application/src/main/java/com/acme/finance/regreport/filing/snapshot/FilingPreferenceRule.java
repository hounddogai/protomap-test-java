package com.acme.finance.regreport.filing.snapshot;

import java.util.List;

/** A rule a filing preference must pass. Check returns its problems, or none. */
public interface FilingPreferenceRule {
    List<String> check(FilingPreference item);
}
