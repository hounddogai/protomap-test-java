package com.acme.finance.taxops.withholding.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingRollupViews {
    private WithholdingRollupViews() {}

    public static WithholdingRollupView toWithholdingRollupView(WithholdingRollup item) {
        return new WithholdingRollupView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getChannel(), 64),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingRollupView> toWithholdingRollupViews(List<WithholdingRollup> items) {
        List<WithholdingRollupView> views = new ArrayList<>();
        for (WithholdingRollup item : items) {
            views.add(toWithholdingRollupView(item));
        }
        return views;
    }

    public static double sumWithholdingRollupView(WithholdingRollupView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedPrincipal + parsedWeight;
    }
}
