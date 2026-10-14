package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a filing record and its current status. */
public final class FilingRecord {
    private final String code;
    private final String title;
    private final double rate;
    private final String reviewer;
    private final String costCenter;
    private final int attempts;
    private final double cost;
    private final int quantity;
    private FilingRecordStatus status;

    public FilingRecord(
            String code,
            String title,
            double rate,
            String reviewer,
            String costCenter,
            int attempts,
            double cost,
            int quantity,
            FilingRecordStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.reviewer = reviewer;
        this.costCenter = costCenter;
        this.attempts = attempts;
        this.cost = cost;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getCost() {
        return cost;
    }

    public int getQuantity() {
        return quantity;
    }

    public FilingRecordStatus getStatus() {
        return status;
    }

    public void setStatus(FilingRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingRecordStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == FilingRecordStatus.RUNNING;
            }
            case RUNNING -> {
                return next == FilingRecordStatus.DONE || next == FilingRecordStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedLoad() {
        return Math.round(((double) quantity - (double) attempts) * 100.0) / 100.0;
    }

    public FilingRecord copy() {
        return new FilingRecord(code, title, rate, reviewer, costCenter, attempts, cost, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
