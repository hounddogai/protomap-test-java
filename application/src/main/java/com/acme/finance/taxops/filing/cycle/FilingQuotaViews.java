package com.acme.finance.taxops.filing.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingQuotaViews {
    private FilingQuotaViews() {}

    public static FilingQuotaView toFilingQuotaView(FilingQuota item) {
        return new FilingQuotaView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Text.truncate(item.getLocale(), 120),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingQuotaView> toFilingQuotaViews(List<FilingQuota> items) {
        List<FilingQuotaView> views = new ArrayList<>();
        for (FilingQuota item : items) {
            views.add(toFilingQuotaView(item));
        }
        return views;
    }

    public static double sumFilingQuotaView(FilingQuotaView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedScore = Double.parseDouble(view.score());
        return parsedBudget + parsedAmount + parsedScore;
    }
}
