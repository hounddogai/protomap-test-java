package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnCycleViews {
    private StatutoryReturnCycleViews() {}

    public static StatutoryReturnCycleView toStatutoryReturnCycleView(StatutoryReturnCycle item) {
        return new StatutoryReturnCycleView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getCounterparty(),
                item.getPhone(),
                Integer.toString(item.getSequence()),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnCycleView> toStatutoryReturnCycleViews(List<StatutoryReturnCycle> items) {
        List<StatutoryReturnCycleView> views = new ArrayList<>();
        for (StatutoryReturnCycle item : items) {
            views.add(toStatutoryReturnCycleView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnCycleView(StatutoryReturnCycleView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return parsedMaximum + (double) parsedSequence;
    }
}
