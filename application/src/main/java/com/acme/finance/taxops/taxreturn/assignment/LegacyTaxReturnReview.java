package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.text.Text;

/** A legacy tax return review. Its code is unique within a tenant. */
public final class LegacyTaxReturnReview {
    private final String code;
    private String label;
    private final double cost;
    private final int priority;
    private String fiscalPeriod;
    private String description;
    private final int valueDate;
    private final double fxRate;
    private LegacyTaxReturnReviewStatus status;

    public LegacyTaxReturnReview(
            String code,
            String label,
            double cost,
            int priority,
            String fiscalPeriod,
            String description,
            int valueDate,
            double fxRate,
            LegacyTaxReturnReviewStatus status) {
        this.code = code;
        this.label = label;
        this.cost = cost;
        this.priority = priority;
        this.fiscalPeriod = fiscalPeriod;
        this.description = description;
        this.valueDate = valueDate;
        this.fxRate = fxRate;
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

    public double getCost() {
        return cost;
    }

    public int getPriority() {
        return priority;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public LegacyTaxReturnReviewStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyTaxReturnReviewStatus status) {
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

    public boolean canMoveTo(LegacyTaxReturnReviewStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LegacyTaxReturnReviewStatus.ARCHIVED;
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

    public void moveTo(LegacyTaxReturnReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy tax return review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveVolume() {
        return Math.round(((double) priority - fxRate) * 100.0) / 100.0;
    }

    public LegacyTaxReturnReview copy() {
        return new LegacyTaxReturnReview(
                code,
                label,
                cost,
                priority,
                fiscalPeriod,
                description,
                valueDate,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
