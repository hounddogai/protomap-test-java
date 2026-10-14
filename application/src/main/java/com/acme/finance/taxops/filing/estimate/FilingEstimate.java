package com.acme.finance.taxops.filing.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a filing estimate and its current status. */
public final class FilingEstimate {
    private final String code;
    private final String name;
    private final String reviewer;
    private final String unit;
    private final double interestRate;
    private FilingEstimateStatus status;

    public FilingEstimate(
            String code,
            String name,
            String reviewer,
            String unit,
            double interestRate,
            FilingEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.unit = unit;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getUnit() {
        return unit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public FilingEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(FilingEstimateStatus status) {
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

    public boolean canMoveTo(FilingEstimateStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == FilingEstimateStatus.SCHEDULED || next == FilingEstimateStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == FilingEstimateStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == FilingEstimateStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == FilingEstimateStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FilingEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "filing estimate", code);
    }

    public double measuredValue() {
        return interestRate;
    }

    public FilingEstimate copy() {
        return new FilingEstimate(code, name, reviewer, unit, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
