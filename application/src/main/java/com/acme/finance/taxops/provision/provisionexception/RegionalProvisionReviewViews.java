package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalProvisionReviewViews {
    private RegionalProvisionReviewViews() {}

    public static RegionalProvisionReviewView toRegionalProvisionReviewView(RegionalProvisionReview item) {
        return new RegionalProvisionReviewView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                item.getNotes(),
                Integer.toString(item.getVersion()),
                item.getDescription(),
                Text.truncate(item.getCurrency(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalProvisionReviewView> toRegionalProvisionReviewViews(List<RegionalProvisionReview> items) {
        List<RegionalProvisionReviewView> views = new ArrayList<>();
        for (RegionalProvisionReview item : items) {
            views.add(toRegionalProvisionReviewView(item));
        }
        return views;
    }

    public static double sumRegionalProvisionReviewView(RegionalProvisionReviewView view) {
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedVersion;
    }
}
