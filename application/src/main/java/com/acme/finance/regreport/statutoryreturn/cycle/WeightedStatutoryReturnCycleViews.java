package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedStatutoryReturnCycleViews {
    private WeightedStatutoryReturnCycleViews() {}

    public static WeightedStatutoryReturnCycleView toWeightedStatutoryReturnCycleView(WeightedStatutoryReturnCycle item) {
        return new WeightedStatutoryReturnCycleView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getValueDate()),
                item.getName(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getLimit()),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedStatutoryReturnCycleView> toWeightedStatutoryReturnCycleViews(List<WeightedStatutoryReturnCycle> items) {
        List<WeightedStatutoryReturnCycleView> views = new ArrayList<>();
        for (WeightedStatutoryReturnCycle item : items) {
            views.add(toWeightedStatutoryReturnCycleView(item));
        }
        return views;
    }

    public static double sumWeightedStatutoryReturnCycleView(WeightedStatutoryReturnCycleView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedVersion + parsedAmount + (double) parsedValueDate;
    }
}
