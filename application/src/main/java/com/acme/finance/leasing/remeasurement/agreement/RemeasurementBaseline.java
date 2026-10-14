package com.acme.finance.leasing.remeasurement.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a remeasurement baseline and its current status. */
public final class RemeasurementBaseline {
    private final String code;
    private final String title;
    private double interestRate;
    private final double score;
    private final boolean approved;
    private RemeasurementBaselineStatus status;

    public RemeasurementBaseline(
            String code,
            String title,
            double interestRate,
            double score,
            boolean approved,
            RemeasurementBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.score = score;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getScore() {
        return score;
    }

    public boolean isApproved() {
        return approved;
    }

    public RemeasurementBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RemeasurementBaselineStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RemeasurementBaselineStatus.READY;
            }
            case WARMING -> {
                return next == RemeasurementBaselineStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedValue() {
        return Math.round(score * interestRate * 100.0) / 100.0;
    }

    public RemeasurementBaseline copy() {
        return new RemeasurementBaseline(code, title, interestRate, score, approved, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
