package com.acme.finance.revrec.standaloneprice.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceRuleViews {
    private StandalonePriceRuleViews() {}

    public static StandalonePriceRuleView toStandalonePriceRuleView(StandalonePriceRule item) {
        return new StandalonePriceRuleView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceRuleView> toStandalonePriceRuleViews(List<StandalonePriceRule> items) {
        List<StandalonePriceRuleView> views = new ArrayList<>();
        for (StandalonePriceRule item : items) {
            views.add(toStandalonePriceRuleView(item));
        }
        return views;
    }

    public static double sumStandalonePriceRuleView(StandalonePriceRuleView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedEndsAt + (double) parsedBatchSize + parsedWeight;
    }
}
