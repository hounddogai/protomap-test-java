package com.acme.finance.spendctl.receipt.receiptquota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedReceiptQuotaViews {
    private CappedReceiptQuotaViews() {}

    public static CappedReceiptQuotaView toCappedReceiptQuotaView(CappedReceiptQuota item) {
        return new CappedReceiptQuotaView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedReceiptQuotaView> toCappedReceiptQuotaViews(List<CappedReceiptQuota> items) {
        List<CappedReceiptQuotaView> views = new ArrayList<>();
        for (CappedReceiptQuota item : items) {
            views.add(toCappedReceiptQuotaView(item));
        }
        return views;
    }

    public static double sumCappedReceiptQuotaView(CappedReceiptQuotaView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedExpiresAt + parsedFxRate;
    }
}
