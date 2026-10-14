package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptTierViews {
    private ReceiptTierViews() {}

    public static ReceiptTierView toReceiptTierView(ReceiptTier item) {
        return new ReceiptTierView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getNotes(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptTierView> toReceiptTierViews(List<ReceiptTier> items) {
        List<ReceiptTierView> views = new ArrayList<>();
        for (ReceiptTier item : items) {
            views.add(toReceiptTierView(item));
        }
        return views;
    }

    public static double sumReceiptTierView(ReceiptTierView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedAmount = Double.parseDouble(view.amountText());
        return (double) parsedTenorDays + (double) parsedAttempts + parsedAmount;
    }
}
