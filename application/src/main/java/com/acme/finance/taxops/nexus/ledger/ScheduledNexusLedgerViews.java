package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledNexusLedgerViews {
    private ScheduledNexusLedgerViews() {}

    public static ScheduledNexusLedgerView toScheduledNexusLedgerView(ScheduledNexusLedger item) {
        return new ScheduledNexusLedgerView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getPhone(),
                item.getCounterparty(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getSegment(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledNexusLedgerView> toScheduledNexusLedgerViews(List<ScheduledNexusLedger> items) {
        List<ScheduledNexusLedgerView> views = new ArrayList<>();
        for (ScheduledNexusLedger item : items) {
            views.add(toScheduledNexusLedgerView(item));
        }
        return views;
    }

    public static double sumScheduledNexusLedgerView(ScheduledNexusLedgerView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedBudget + (double) parsedEndsAt + parsedAmount;
    }
}
