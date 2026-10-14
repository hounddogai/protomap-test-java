package com.acme.finance.revrec.contract.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultContractRequestViews {
    private DefaultContractRequestViews() {}

    public static DefaultContractRequestView toDefaultContractRequestView(DefaultContractRequest item) {
        return new DefaultContractRequestView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getRegion(),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultContractRequestView> toDefaultContractRequestViews(List<DefaultContractRequest> items) {
        List<DefaultContractRequestView> views = new ArrayList<>();
        for (DefaultContractRequest item : items) {
            views.add(toDefaultContractRequestView(item));
        }
        return views;
    }

    public static double sumDefaultContractRequestView(DefaultContractRequestView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedMaximum;
    }
}
