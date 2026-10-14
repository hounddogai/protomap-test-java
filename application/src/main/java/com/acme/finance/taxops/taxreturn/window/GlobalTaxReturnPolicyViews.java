package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalTaxReturnPolicyViews {
    private GlobalTaxReturnPolicyViews() {}

    public static GlobalTaxReturnPolicyView toGlobalTaxReturnPolicyView(GlobalTaxReturnPolicy item) {
        return new GlobalTaxReturnPolicyView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalTaxReturnPolicyView> toGlobalTaxReturnPolicyViews(List<GlobalTaxReturnPolicy> items) {
        List<GlobalTaxReturnPolicyView> views = new ArrayList<>();
        for (GlobalTaxReturnPolicy item : items) {
            views.add(toGlobalTaxReturnPolicyView(item));
        }
        return views;
    }

    public static double sumGlobalTaxReturnPolicyView(GlobalTaxReturnPolicyView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedExposure + (double) parsedEndsAt + parsedTaxRate;
    }
}
