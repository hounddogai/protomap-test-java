package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureAllocationViews {
    private ExposureAllocationViews() {}

    public static ExposureAllocationView toExposureAllocationView(ExposureAllocation item) {
        return new ExposureAllocationView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureAllocationView> toExposureAllocationViews(List<ExposureAllocation> items) {
        List<ExposureAllocationView> views = new ArrayList<>();
        for (ExposureAllocation item : items) {
            views.add(toExposureAllocationView(item));
        }
        return views;
    }

    public static double sumExposureAllocationView(ExposureAllocationView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        return parsedRatio;
    }
}
