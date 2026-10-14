package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.numbers.Numbers;

public final class AdaptiveReceiptNoticePolicies {
    private AdaptiveReceiptNoticePolicies() {}

    public static String adaptiveReceiptNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int adaptiveReceiptNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
