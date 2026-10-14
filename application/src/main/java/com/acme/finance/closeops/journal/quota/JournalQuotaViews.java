package com.acme.finance.closeops.journal.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalQuotaViews {
    private JournalQuotaViews() {}

    public static JournalQuotaView toJournalQuotaView(JournalQuota item) {
        return new JournalQuotaView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getCategory(), 40),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getExternalRef(),
                item.getChannel(),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalQuotaView> toJournalQuotaViews(List<JournalQuota> items) {
        List<JournalQuotaView> views = new ArrayList<>();
        for (JournalQuota item : items) {
            views.add(toJournalQuotaView(item));
        }
        return views;
    }

    public static double sumJournalQuotaView(JournalQuotaView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedCost = Double.parseDouble(view.costText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedScore + parsedCost + parsedPrincipal;
    }
}
