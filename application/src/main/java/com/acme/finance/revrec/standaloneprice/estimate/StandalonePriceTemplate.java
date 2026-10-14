package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.text.Text;

/** One standalone price template, with what the planners need to act on it. */
public final class StandalonePriceTemplate {
    private final String code;
    private final String label;
    private double interestRate;
    private int updatedAt;
    private double floorValue;
    private int bookingDate;
    private final int attempts;
    private final double minimum;
    private final double score;
    private StandalonePriceTemplateStatus status;

    public StandalonePriceTemplate(
            String code,
            String label,
            double interestRate,
            int updatedAt,
            double floorValue,
            int bookingDate,
            int attempts,
            double minimum,
            double score,
            StandalonePriceTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.updatedAt = updatedAt;
        this.floorValue = floorValue;
        this.bookingDate = bookingDate;
        this.attempts = attempts;
        this.minimum = minimum;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getScore() {
        return score;
    }

    public StandalonePriceTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceTemplateStatus status) {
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

    public boolean canMoveTo(StandalonePriceTemplateStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == StandalonePriceTemplateStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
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
                return next == StandalonePriceTemplateStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedVolume() {
        return Math.round((score + minimum) * 100.0) / 100.0;
    }

    public StandalonePriceTemplate copy() {
        return new StandalonePriceTemplate(
                code,
                label,
                interestRate,
                updatedAt,
                floorValue,
                bookingDate,
                attempts,
                minimum,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
