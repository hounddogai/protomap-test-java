package com.acme.finance.spendctl.approvalchain.forecast;

import java.util.List;

/** A rule a approval chain forecast must pass. Check returns its problems, or none. */
public interface ApprovalChainForecastRule {
    List<String> check(ApprovalChainForecast item);
}
