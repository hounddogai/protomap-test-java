package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineScoreViews {
    private CreditLineScoreViews() {}

    public static CreditLineScoreView toCreditLineScoreView(CreditLineScore item) {
        return new CreditLineScoreView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getExpiresAt()),
                item.getChannel(),
                Text.truncate(item.getSummary(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineScoreView> toCreditLineScoreViews(List<CreditLineScore> items) {
        List<CreditLineScoreView> views = new ArrayList<>();
        for (CreditLineScore item : items) {
            views.add(toCreditLineScoreView(item));
        }
        return views;
    }

    public static double sumCreditLineScoreView(CreditLineScoreView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedWeight = Double.parseDouble(view.weightText());
        return (double) parsedRevision + (double) parsedDurationMinutes + parsedWeight;
    }
}
