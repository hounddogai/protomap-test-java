package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.text.Text;

/** One capital call estimate, with what the planners need to act on it. */
public final class CapitalCallEstimate {
    private String code;
    private final String label;
    private int endsAt;
    private final String summary;
    private final double exposure;
    private final String category;
    private CapitalCallEstimateStatus status;

    public CapitalCallEstimate(
            String code,
            String label,
            int endsAt,
            String summary,
            double exposure,
            String category,
            CapitalCallEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.endsAt = endsAt;
        this.summary = summary;
        this.exposure = exposure;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getSummary() {
        return summary;
    }

    public double getExposure() {
        return exposure;
    }

    public String getCategory() {
        return category;
    }

    public CapitalCallEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallEstimateStatus status) {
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

    public boolean canMoveTo(CapitalCallEstimateStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == CapitalCallEstimateStatus.RESOLVED || next == CapitalCallEstimateStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == CapitalCallEstimateStatus.REOPENED || next == CapitalCallEstimateStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == CapitalCallEstimateStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "capital call estimate", code);
    }

    public double effectiveValue() {
        return Math.round(((double) endsAt - exposure) * 100.0) / 100.0;
    }

    public CapitalCallEstimate copy() {
        return new CapitalCallEstimate(code, label, endsAt, summary, exposure, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
