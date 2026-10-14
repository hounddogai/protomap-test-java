package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryStandalonePriceScoreViews {
    private PrimaryStandalonePriceScoreViews() {}

    public static PrimaryStandalonePriceScoreView toPrimaryStandalonePriceScoreView(PrimaryStandalonePriceScore item) {
        return new PrimaryStandalonePriceScoreView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getDescription(), 40),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryStandalonePriceScoreView> toPrimaryStandalonePriceScoreViews(List<PrimaryStandalonePriceScore> items) {
        List<PrimaryStandalonePriceScoreView> views = new ArrayList<>();
        for (PrimaryStandalonePriceScore item : items) {
            views.add(toPrimaryStandalonePriceScoreView(item));
        }
        return views;
    }

    public static double sumPrimaryStandalonePriceScoreView(PrimaryStandalonePriceScoreView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedAttempts + (double) parsedQuantity + (double) parsedCreatedAt;
    }
}
