package com.acme.finance.revrec.contract.forecast;

import java.util.List;

/** A rule a contract forecast must pass. Check returns its problems, or none. */
public interface ContractForecastRule {
    List<String> check(ContractForecast item);
}
