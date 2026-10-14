package com.acme.finance.investor.fund.assignment;

/** One step of the fund template calculation. */
public interface FundTemplateStep {
    String describe();

    double adjust(FundTemplate item, double value);
}
