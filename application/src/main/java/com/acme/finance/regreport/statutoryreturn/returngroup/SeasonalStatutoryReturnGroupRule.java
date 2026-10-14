package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.List;

/** A rule a seasonal statutory return group must pass. Check returns its problems, or none. */
public interface SeasonalStatutoryReturnGroupRule {
    List<String> check(SeasonalStatutoryReturnGroup item);
}
