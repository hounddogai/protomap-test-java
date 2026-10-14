package com.acme.finance.regreport.filing.profile;

import java.util.List;

/** A rule a filing profile must pass. Check returns its problems, or none. */
public interface FilingProfileRule {
    List<String> check(FilingProfile item);
}
