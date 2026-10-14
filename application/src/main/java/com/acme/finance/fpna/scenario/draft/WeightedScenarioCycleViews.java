package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedScenarioCycleViews {
    private WeightedScenarioCycleViews() {}

    public static WeightedScenarioCycleView toWeightedScenarioCycleView(WeightedScenarioCycle item) {
        return new WeightedScenarioCycleView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getSource(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedScenarioCycleView> toWeightedScenarioCycleViews(List<WeightedScenarioCycle> items) {
        List<WeightedScenarioCycleView> views = new ArrayList<>();
        for (WeightedScenarioCycle item : items) {
            views.add(toWeightedScenarioCycleView(item));
        }
        return views;
    }

    public static double sumWeightedScenarioCycleView(WeightedScenarioCycleView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedTenorDays;
    }
}
