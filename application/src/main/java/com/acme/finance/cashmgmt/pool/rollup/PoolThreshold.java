package com.acme.finance.cashmgmt.pool.rollup;

import com.acme.finance.kit.text.Text;

/** One pool threshold, with what the planners need to act on it. */
public final class PoolThreshold {
    private final String code;
    private String title;
    private final int capacity;
    private final String locale;
    private String country;
    private final String label;
    private final double margin;
    private final String summary;
    private final double ceiling;
    private final double taxRate;
    private final double threshold;
    private PoolThresholdStatus status;

    public PoolThreshold(
            String code,
            String title,
            int capacity,
            String locale,
            String country,
            String label,
            double margin,
            String summary,
            double ceiling,
            double taxRate,
            double threshold,
            PoolThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.locale = locale;
        this.country = country;
        this.label = label;
        this.margin = margin;
        this.summary = summary;
        this.ceiling = ceiling;
        this.taxRate = taxRate;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getLocale() {
        return locale;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getLabel() {
        return label;
    }

    public double getMargin() {
        return margin;
    }

    public String getSummary() {
        return summary;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getThreshold() {
        return threshold;
    }

    public PoolThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(PoolThresholdStatus status) {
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

    public boolean canMoveTo(PoolThresholdStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PoolThresholdStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == PoolThresholdStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PoolThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedLoad() {
        return Math.round(ceiling * (double) capacity * 100.0) / 100.0;
    }

    public PoolThreshold copy() {
        return new PoolThreshold(
                code,
                title,
                capacity,
                locale,
                country,
                label,
                margin,
                summary,
                ceiling,
                taxRate,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
