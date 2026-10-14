package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredTaxReturnPolicyViews {
    private TieredTaxReturnPolicyViews() {}

    public static TieredTaxReturnPolicyView toTieredTaxReturnPolicyView(TieredTaxReturnPolicy item) {
        return new TieredTaxReturnPolicyView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredTaxReturnPolicyView> toTieredTaxReturnPolicyViews(List<TieredTaxReturnPolicy> items) {
        List<TieredTaxReturnPolicyView> views = new ArrayList<>();
        for (TieredTaxReturnPolicy item : items) {
            views.add(toTieredTaxReturnPolicyView(item));
        }
        return views;
    }

    public static double sumTieredTaxReturnPolicyView(TieredTaxReturnPolicyView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedLimit = Integer.parseInt(view.limitText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedTaxRate + (double) parsedLimit + (double) parsedEndsAt;
    }
}
