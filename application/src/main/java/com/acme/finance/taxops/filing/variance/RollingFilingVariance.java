package com.acme.finance.taxops.filing.variance;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A rolling filing variance as the filing team keeps it. */
public final class RollingFilingVariance {
    private final String code;
    private String label;
    private final Map<String, String> attributes;
    private final double budget;
    private int startsAt;
    private final String description;
    private final String costCenter;
    private final String title;
    private RollingFilingVarianceStatus status;

    public RollingFilingVariance(
            String code,
            String label,
            Map<String, String> attributes,
            double budget,
            int startsAt,
            String description,
            String costCenter,
            String title,
            RollingFilingVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.attributes = attributes;
        this.budget = budget;
        this.startsAt = startsAt;
        this.description = description;
        this.costCenter = costCenter;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getBudget() {
        return budget;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getDescription() {
        return description;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getTitle() {
        return title;
    }

    public RollingFilingVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(RollingFilingVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingFilingVarianceStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RollingFilingVarianceStatus.REJECTED;
            }
            case APPROVED -> {
                return next == RollingFilingVarianceStatus.REJECTED || next == RollingFilingVarianceStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingFilingVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling filing variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double netLoad() {
        return Math.round((budget - (double) startsAt) * 100.0) / 100.0;
    }

    public RollingFilingVariance copy() {
        return new RollingFilingVariance(
                code,
                label,
                attributes,
                budget,
                startsAt,
                description,
                costCenter,
                title,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
