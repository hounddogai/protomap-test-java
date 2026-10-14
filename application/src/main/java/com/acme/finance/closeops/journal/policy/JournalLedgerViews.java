package com.acme.finance.closeops.journal.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalLedgerViews {
    private JournalLedgerViews() {}

    public static JournalLedgerView toJournalLedgerView(JournalLedger item) {
        return new JournalLedgerView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getEntityCode(), 120),
                item.getRegion(),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalLedgerView> toJournalLedgerViews(List<JournalLedger> items) {
        List<JournalLedgerView> views = new ArrayList<>();
        for (JournalLedger item : items) {
            views.add(toJournalLedgerView(item));
        }
        return views;
    }

    public static double sumJournalLedgerView(JournalLedgerView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedLimit = Integer.parseInt(view.limitText());
        return (double) parsedTenorDays + parsedRate + (double) parsedLimit;
    }
}
