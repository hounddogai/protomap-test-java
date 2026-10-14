package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantRequestViews {
    private CovenantRequestViews() {}

    public static CovenantRequestView toCovenantRequestView(CovenantRequest item) {
        return new CovenantRequestView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 40),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getRevision()),
                item.getChannel(),
                item.getTitle(),
                item.getDescription(),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantRequestView> toCovenantRequestViews(List<CovenantRequest> items) {
        List<CovenantRequestView> views = new ArrayList<>();
        for (CovenantRequest item : items) {
            views.add(toCovenantRequestView(item));
        }
        return views;
    }

    public static double sumCovenantRequestView(CovenantRequestView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedRevision;
    }
}
