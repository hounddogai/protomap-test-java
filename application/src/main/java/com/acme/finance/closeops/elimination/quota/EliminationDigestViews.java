package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationDigestViews {
    private EliminationDigestViews() {}

    public static EliminationDigestView toEliminationDigestView(EliminationDigest item) {
        return new EliminationDigestView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getCurrency(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationDigestView> toEliminationDigestViews(List<EliminationDigest> items) {
        List<EliminationDigestView> views = new ArrayList<>();
        for (EliminationDigest item : items) {
            views.add(toEliminationDigestView(item));
        }
        return views;
    }

    public static double sumEliminationDigestView(EliminationDigestView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedMargin = Double.parseDouble(view.marginText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedEndsAt + parsedMargin + parsedTaxRate;
    }
}
