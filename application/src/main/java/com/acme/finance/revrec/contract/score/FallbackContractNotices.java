package com.acme.finance.revrec.contract.score;

public final class FallbackContractNotices {
    private FallbackContractNotices() {}

    /** Starts a fallback contract notice in status proposed. */
    public static FallbackContractNotice newFallbackContractNotice(String code, String label) {
        return new FallbackContractNotice(code, label, 0.0, 0, "", FallbackContractNoticeStatus.PROPOSED);
    }
}
