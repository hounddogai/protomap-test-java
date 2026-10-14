package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredDriverOverrideViews {
    private TieredDriverOverrideViews() {}

    public static TieredDriverOverrideView toTieredDriverOverrideView(TieredDriverOverride item) {
        return new TieredDriverOverrideView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getLimit()),
                item.getSegment(),
                item.getChecksum(),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredDriverOverrideView> toTieredDriverOverrideViews(List<TieredDriverOverride> items) {
        List<TieredDriverOverrideView> views = new ArrayList<>();
        for (TieredDriverOverride item : items) {
            views.add(toTieredDriverOverrideView(item));
        }
        return views;
    }

    public static double sumTieredDriverOverrideView(TieredDriverOverrideView view) {
        int parsedLimit = Integer.parseInt(view.limitText());
        return (double) parsedLimit;
    }
}
