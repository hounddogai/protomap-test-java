package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualStandalonePriceRuleViews {
    private ManualStandalonePriceRuleViews() {}

    public static ManualStandalonePriceRuleView toManualStandalonePriceRuleView(ManualStandalonePriceRule item) {
        return new ManualStandalonePriceRuleView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 40),
                item.getRegion(),
                item.getLocale(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualStandalonePriceRuleView> toManualStandalonePriceRuleViews(List<ManualStandalonePriceRule> items) {
        List<ManualStandalonePriceRuleView> views = new ArrayList<>();
        for (ManualStandalonePriceRule item : items) {
            views.add(toManualStandalonePriceRuleView(item));
        }
        return views;
    }

    public static double sumManualStandalonePriceRuleView(ManualStandalonePriceRuleView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
