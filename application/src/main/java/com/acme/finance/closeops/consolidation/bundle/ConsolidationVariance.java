package com.acme.finance.closeops.consolidation.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a consolidation variance and its current status. */
public final class ConsolidationVariance {
    private final String code;
    private String label;
    private int updatedAt;
    private final double rate;
    private int startsAt;
    private double margin;
    private ConsolidationVarianceStatus status;

    public ConsolidationVariance(
            String code,
            String label,
            int updatedAt,
            double rate,
            int startsAt,
            double margin,
            ConsolidationVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.rate = rate;
        this.startsAt = startsAt;
        this.margin = margin;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getRate() {
        return rate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public ConsolidationVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ConsolidationVarianceStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ConsolidationVarianceStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round(((double) startsAt - margin) * 100.0) / 100.0;
    }

    public ConsolidationVariance copy() {
        return new ConsolidationVariance(code, label, updatedAt, rate, startsAt, margin, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
