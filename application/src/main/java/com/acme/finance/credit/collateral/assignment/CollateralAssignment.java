package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.text.Text;

/** A collateral assignment as the collateral team keeps it. */
public final class CollateralAssignment {
    private String code;
    private final String label;
    private final String segment;
    private final int capacity;
    private int expiresAt;
    private double rate;
    private double discount;
    private final double fxRate;
    private String summary;
    private final int graceDays;
    private final int valueDate;
    private CollateralAssignmentStatus status;

    public CollateralAssignment(
            String code,
            String label,
            String segment,
            int capacity,
            int expiresAt,
            double rate,
            double discount,
            double fxRate,
            String summary,
            int graceDays,
            int valueDate,
            CollateralAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.capacity = capacity;
        this.expiresAt = expiresAt;
        this.rate = rate;
        this.discount = discount;
        this.fxRate = fxRate;
        this.summary = summary;
        this.graceDays = graceDays;
        this.valueDate = valueDate;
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

    public String getSegment() {
        return segment;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public CollateralAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CollateralAssignmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == CollateralAssignmentStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CollateralAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netExposure() {
        return Math.round(((double) graceDays - rate) * 100.0) / 100.0;
    }

    public CollateralAssignment copy() {
        return new CollateralAssignment(
                code,
                label,
                segment,
                capacity,
                expiresAt,
                rate,
                discount,
                fxRate,
                summary,
                graceDays,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
