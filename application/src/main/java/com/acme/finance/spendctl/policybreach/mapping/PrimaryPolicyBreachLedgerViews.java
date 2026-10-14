package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryPolicyBreachLedgerViews {
    private PrimaryPolicyBreachLedgerViews() {}

    public static PrimaryPolicyBreachLedgerView toPrimaryPolicyBreachLedgerView(PrimaryPolicyBreachLedger item) {
        return new PrimaryPolicyBreachLedgerView(
                item.getCode(),
                item.getTitle(),
                item.getExternalRef(),
                Text.truncate(item.getSource(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getPhone(),
                item.getSummary(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryPolicyBreachLedgerView> toPrimaryPolicyBreachLedgerViews(List<PrimaryPolicyBreachLedger> items) {
        List<PrimaryPolicyBreachLedgerView> views = new ArrayList<>();
        for (PrimaryPolicyBreachLedger item : items) {
            views.add(toPrimaryPolicyBreachLedgerView(item));
        }
        return views;
    }

    public static double sumPrimaryPolicyBreachLedgerView(PrimaryPolicyBreachLedgerView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return parsedRatio + parsedAmount + (double) parsedRetries;
    }
}
