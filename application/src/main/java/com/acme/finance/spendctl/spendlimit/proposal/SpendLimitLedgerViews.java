package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitLedgerViews {
    private SpendLimitLedgerViews() {}

    public static SpendLimitLedgerView toSpendLimitLedgerView(SpendLimitLedger item) {
        return new SpendLimitLedgerView(
                item.getCode(),
                item.getLabel(),
                item.getInvoiceRef(),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getCostCenter(), 120),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getSource(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitLedgerView> toSpendLimitLedgerViews(List<SpendLimitLedger> items) {
        List<SpendLimitLedgerView> views = new ArrayList<>();
        for (SpendLimitLedger item : items) {
            views.add(toSpendLimitLedgerView(item));
        }
        return views;
    }

    public static double sumSpendLimitLedgerView(SpendLimitLedgerView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedCost = Double.parseDouble(view.costText());
        return (double) parsedValueDate + (double) parsedQuantity + parsedCost;
    }
}
