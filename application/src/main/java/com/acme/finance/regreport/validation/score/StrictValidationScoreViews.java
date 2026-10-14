package com.acme.finance.regreport.validation.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictValidationScoreViews {
    private StrictValidationScoreViews() {}

    public static StrictValidationScoreView toStrictValidationScoreView(StrictValidationScore item) {
        return new StrictValidationScoreView(
                item.getCode(),
                item.getTitle(),
                item.getCategory(),
                Text.truncate(item.getCountry(), 64),
                String.valueOf(item.isActive()),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictValidationScoreView> toStrictValidationScoreViews(List<StrictValidationScore> items) {
        List<StrictValidationScoreView> views = new ArrayList<>();
        for (StrictValidationScore item : items) {
            views.add(toStrictValidationScoreView(item));
        }
        return views;
    }

    public static double sumStrictValidationScoreView(StrictValidationScoreView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
