package com.acme.finance.spendctl.approvalchain.forecast;

/** One step of the approval chain forecast calculation. */
public interface ApprovalChainForecastModifier {
    String describe();

    double adjust(ApprovalChainForecast item, double value);
}
