package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.List;

/** A rule a regional statutory return target must pass. Check returns its problems, or none. */
public interface RegionalStatutoryReturnTargetRule {
    List<String> check(RegionalStatutoryReturnTarget item);
}
