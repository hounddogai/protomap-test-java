package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.text.Text;

/** A seasonal performance obligation bundle as the performance obligation team keeps it. */
public final class SeasonalPerformanceObligationBundle {
    private final String code;
    private final String label;
    private int expiresAt;
    private final String category;
    private final String title;
    private SeasonalPerformanceObligationBundleStatus status;

    public SeasonalPerformanceObligationBundle(
            String code,
            String label,
            int expiresAt,
            String category,
            String title,
            SeasonalPerformanceObligationBundleStatus status) {
        this.code = code;
        this.label = label;
        this.expiresAt = expiresAt;
        this.category = category;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCategory() {
        return category;
    }

    public String getTitle() {
        return title;
    }

    public SeasonalPerformanceObligationBundleStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalPerformanceObligationBundleStatus status) {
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

    public boolean canMoveTo(SeasonalPerformanceObligationBundleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SeasonalPerformanceObligationBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal performance obligation bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "seasonal performance obligation bundle", code);
    }

    public double measuredValue() {
        return (double) expiresAt;
    }

    public SeasonalPerformanceObligationBundle copy() {
        return new SeasonalPerformanceObligationBundle(code, label, expiresAt, category, title, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
