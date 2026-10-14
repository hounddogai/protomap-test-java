package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingReceiptAllocationViews {
    private PendingReceiptAllocationViews() {}

    public static PendingReceiptAllocationView toPendingReceiptAllocationView(PendingReceiptAllocation item) {
        return new PendingReceiptAllocationView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getSource(),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingReceiptAllocationView> toPendingReceiptAllocationViews(List<PendingReceiptAllocation> items) {
        List<PendingReceiptAllocationView> views = new ArrayList<>();
        for (PendingReceiptAllocation item : items) {
            views.add(toPendingReceiptAllocationView(item));
        }
        return views;
    }

    public static double sumPendingReceiptAllocationView(PendingReceiptAllocationView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return (double) parsedGraceDays + parsedTaxRate + (double) parsedTenorDays;
    }
}
