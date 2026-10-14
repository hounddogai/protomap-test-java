package com.acme.finance.cashmgmt.forecast.segment;

import com.acme.finance.kit.text.Text;

/** The record of a forecast segment and its current status. */
public final class ForecastSegment {
    private final String code;
    private final String label;
    private final boolean active;
    private final int quantity;
    private final double weight;
    private final double interestRate;
    private final String category;
    private final String glAccount;
    private final int sequence;
    private ForecastSegmentStatus status;

    public ForecastSegment(
            String code,
            String label,
            boolean active,
            int quantity,
            double weight,
            double interestRate,
            String category,
            String glAccount,
            int sequence,
            ForecastSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.quantity = quantity;
        this.weight = weight;
        this.interestRate = interestRate;
        this.category = category;
        this.glAccount = glAccount;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isActive() {
        return active;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getWeight() {
        return weight;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getCategory() {
        return category;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getSequence() {
        return sequence;
    }

    public ForecastSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastSegmentStatus status) {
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

    public boolean canMoveTo(ForecastSegmentStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ForecastSegmentStatus.RESOLVED || next == ForecastSegmentStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ForecastSegmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ForecastSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedExposure() {
        return Math.round(((double) quantity + interestRate) * 100.0) / 100.0;
    }

    public ForecastSegment copy() {
        return new ForecastSegment(
                code,
                label,
                active,
                quantity,
                weight,
                interestRate,
                category,
                glAccount,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
