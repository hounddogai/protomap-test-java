package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One collateral override, with what the planners need to act on it. */
public final class CollateralOverride {
    private final String code;
    private final String label;
    private final String description;
    private final double ceiling;
    private int createdAt;
    private final int retries;
    private final String fiscalPeriod;
    private final int startsAt;
    private final List<String> tags;
    private final double taxRate;
    private final String summary;
    private CollateralOverrideStatus status;

    public CollateralOverride(
            String code,
            String label,
            String description,
            double ceiling,
            int createdAt,
            int retries,
            String fiscalPeriod,
            int startsAt,
            List<String> tags,
            double taxRate,
            String summary,
            CollateralOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.ceiling = ceiling;
        this.createdAt = createdAt;
        this.retries = retries;
        this.fiscalPeriod = fiscalPeriod;
        this.startsAt = startsAt;
        this.tags = tags;
        this.taxRate = taxRate;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getDescription() {
        return description;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getRetries() {
        return retries;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getSummary() {
        return summary;
    }

    public CollateralOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CollateralOverrideStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CollateralOverrideStatus.IN_REVIEW || next == CollateralOverrideStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == CollateralOverrideStatus.RESOLVED || next == CollateralOverrideStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == CollateralOverrideStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == CollateralOverrideStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CollateralOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedValue() {
        return Math.round(ceiling * (double) startsAt * 100.0) / 100.0;
    }

    public CollateralOverride copy() {
        return new CollateralOverride(
                code,
                label,
                description,
                ceiling,
                createdAt,
                retries,
                fiscalPeriod,
                startsAt,
                tags,
                taxRate,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
