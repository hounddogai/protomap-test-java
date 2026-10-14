package com.acme.finance.revrec.contract.quota;

import java.util.List;

/** A rule a legacy contract forecast must pass. Check returns its problems, or none. */
public interface LegacyContractForecastRule {
    List<String> check(LegacyContractForecast item);
}
