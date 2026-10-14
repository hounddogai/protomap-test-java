package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.List;

/** A rule a seasonal statutory return bundle must pass. Check returns its problems, or none. */
public interface SeasonalStatutoryReturnBundleRule {
    List<String> check(SeasonalStatutoryReturnBundle item);
}
