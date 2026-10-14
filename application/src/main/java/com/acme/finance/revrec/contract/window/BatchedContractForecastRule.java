package com.acme.finance.revrec.contract.window;

import java.util.List;

/** A rule a batched contract forecast must pass. Check returns its problems, or none. */
public interface BatchedContractForecastRule {
    List<String> check(BatchedContractForecast item);
}
