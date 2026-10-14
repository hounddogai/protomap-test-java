package com.acme.finance.investor.capitalcall.request;

import java.util.List;

/** A rule a seasonal capital call request must pass. Check returns its problems, or none. */
public interface SeasonalCapitalCallRequestRule {
    List<String> check(SeasonalCapitalCallRequest item);
}
