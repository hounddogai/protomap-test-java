package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.text.Text;

/** The record of a capital call notice and its current status. */
public final class CapitalCallNotice {
    private String code;
    private String label;
    private double threshold;
    private final boolean pinned;
    private int batchSize;
    private final String timezone;
    private final double cost;
    private double amount;
    private final int retries;
    private final int bookingDate;
    private final String description;
    private CapitalCallNoticeStatus status;

    public CapitalCallNotice(
            String code,
            String label,
            double threshold,
            boolean pinned,
            int batchSize,
            String timezone,
            double cost,
            double amount,
            int retries,
            int bookingDate,
            String description,
            CapitalCallNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.pinned = pinned;
        this.batchSize = batchSize;
        this.timezone = timezone;
        this.cost = cost;
        this.amount = amount;
        this.retries = retries;
        this.bookingDate = bookingDate;
        this.description = description;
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

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getCost() {
        return cost;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getRetries() {
        return retries;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getDescription() {
        return description;
    }

    public CapitalCallNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CapitalCallNoticeStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "capital call notice", code);
    }

    public double netValue() {
        return Math.round(((double) retries + threshold) * 100.0) / 100.0;
    }

    public CapitalCallNotice copy() {
        return new CapitalCallNotice(
                code,
                label,
                threshold,
                pinned,
                batchSize,
                timezone,
                cost,
                amount,
                retries,
                bookingDate,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
