package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantVarianceViews {
    private CovenantVarianceViews() {}

    public static CovenantVarianceView toCovenantVarianceView(CovenantVariance item) {
        return new CovenantVarianceView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getOwnerId(), 120),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getPriority()),
                item.getLocale(),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantVarianceView> toCovenantVarianceViews(List<CovenantVariance> items) {
        List<CovenantVarianceView> views = new ArrayList<>();
        for (CovenantVariance item : items) {
            views.add(toCovenantVarianceView(item));
        }
        return views;
    }

    public static double sumCovenantVarianceView(CovenantVarianceView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedUpdatedAt + parsedMinimum + (double) parsedPriority;
    }
}
