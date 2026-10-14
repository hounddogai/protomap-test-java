package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.text.Text;

/** The record of a commitment forecast and its current status. */
public final class CommitmentForecast {
    private String code;
    private String label;
    private double minimum;
    private int retries;
    private double ceiling;
    private CommitmentForecastStatus status;

    public CommitmentForecast(
            String code,
            String label,
            double minimum,
            int retries,
            double ceiling,
            CommitmentForecastStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.retries = retries;
        this.ceiling = ceiling;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public CommitmentForecastStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentForecastStatus status) {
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

    public boolean canMoveTo(CommitmentForecastStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CommitmentForecastStatus.WARMING;
            }
            case WARMING -> {
                return next == CommitmentForecastStatus.STOPPED;
            }
            case READY -> {
                return next == CommitmentForecastStatus.DRAINING || next == CommitmentForecastStatus.STOPPED;
            }
            case DRAINING -> {
                return next == CommitmentForecastStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round((minimum + (double) retries) * 100.0) / 100.0;
    }

    public CommitmentForecast copy() {
        return new CommitmentForecast(code, label, minimum, retries, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
