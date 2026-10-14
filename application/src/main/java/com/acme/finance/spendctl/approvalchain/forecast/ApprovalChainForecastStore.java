package com.acme.finance.spendctl.approvalchain.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain forecasts by code. */
public interface ApprovalChainForecastStore {
    Optional<ApprovalChainForecast> find(String code);

    void save(ApprovalChainForecast item);

    boolean remove(String code);

    List<ApprovalChainForecast> list();
}
