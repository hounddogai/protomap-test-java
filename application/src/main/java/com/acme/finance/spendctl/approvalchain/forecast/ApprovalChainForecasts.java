package com.acme.finance.spendctl.approvalchain.forecast;

public final class ApprovalChainForecasts {
    private ApprovalChainForecasts() {}

    /** Starts a approval chain forecast in status planned. */
    public static ApprovalChainForecast newApprovalChainForecast(String code, String title) {
        return new ApprovalChainForecast(code, title, 0.0, 0.0, 0.0, 0, 0.0, ApprovalChainForecastStatus.PLANNED);
    }
}
