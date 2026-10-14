package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.text.Text;

/** The record of a renewal threshold and its current status. */
public final class RenewalThreshold {
    private String code;
    private final String title;
    private final double taxRate;
    private int endsAt;
    private double ratio;
    private final String summary;
    private String unit;
    private final String category;
    private RenewalThresholdStatus status;

    public RenewalThreshold(
            String code,
            String title,
            double taxRate,
            int endsAt,
            double ratio,
            String summary,
            String unit,
            String category,
            RenewalThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.endsAt = endsAt;
        this.ratio = ratio;
        this.summary = summary;
        this.unit = unit;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getSummary() {
        return summary;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCategory() {
        return category;
    }

    public RenewalThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalThresholdStatus status) {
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

    public boolean canMoveTo(RenewalThresholdStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RenewalThresholdStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == RenewalThresholdStatus.RESOLVED || next == RenewalThresholdStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == RenewalThresholdStatus.REOPENED || next == RenewalThresholdStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RenewalThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "renewal threshold", code);
    }

    public double effectiveValue() {
        return Math.round(((double) endsAt - taxRate) * 100.0) / 100.0;
    }

    public RenewalThreshold copy() {
        return new RenewalThreshold(code, title, taxRate, endsAt, ratio, summary, unit, category, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
