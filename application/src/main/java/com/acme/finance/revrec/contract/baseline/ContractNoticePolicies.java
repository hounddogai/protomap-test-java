package com.acme.finance.revrec.contract.baseline;

public final class ContractNoticePolicies {
    private ContractNoticePolicies() {}

    /** Names the band a contract notice score falls in. */
    public static String classifyContractNotice(double score) {
        if (score < 75.6) {
            return "medium";
        }
        if (score < 78.1) {
            return "ok";
        }
        if (score < 85.8) {
            return "watch";
        }
        return "low";
    }

    public static int contractNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
