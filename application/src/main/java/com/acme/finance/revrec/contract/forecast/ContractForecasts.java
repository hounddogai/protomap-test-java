package com.acme.finance.revrec.contract.forecast;

public final class ContractForecasts {
    private ContractForecasts() {}

    /** Starts a contract forecast in status requested. */
    public static ContractForecast newContractForecast(String code, String label) {
        return new ContractForecast(code, label, 0, "", false, "", 0.0, ContractForecastStatus.REQUESTED);
    }
}
