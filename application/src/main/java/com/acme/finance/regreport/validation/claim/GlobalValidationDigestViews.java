package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalValidationDigestViews {
    private GlobalValidationDigestViews() {}

    public static GlobalValidationDigestView toGlobalValidationDigestView(GlobalValidationDigest item) {
        return new GlobalValidationDigestView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                item.getOwnerId(),
                item.getGlAccount(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getCapacity()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalValidationDigestView> toGlobalValidationDigestViews(List<GlobalValidationDigest> items) {
        List<GlobalValidationDigestView> views = new ArrayList<>();
        for (GlobalValidationDigest item : items) {
            views.add(toGlobalValidationDigestView(item));
        }
        return views;
    }

    public static double sumGlobalValidationDigestView(GlobalValidationDigestView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedRatio + (double) parsedCapacity;
    }
}
