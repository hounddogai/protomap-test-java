package com.acme.finance.spendctl.approvalchain.threshold;

public final class ApprovalChainMetrics {
    private ApprovalChainMetrics() {}

    /** Starts a approval chain metric in status proposed. */
    public static ApprovalChainMetric newApprovalChainMetric(String code, String title) {
        return new ApprovalChainMetric(code, title, 0.0, 0.0, "", "", ApprovalChainMetricStatus.PROPOSED);
    }
}
