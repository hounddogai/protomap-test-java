package com.acme.finance.regreport.statutoryreturn.request;

import java.util.List;

/** A rule a seasonal statutory return request must pass. Check returns its problems, or none. */
public interface SeasonalStatutoryReturnRequestRule {
    List<String> check(SeasonalStatutoryReturnRequest item);
}
