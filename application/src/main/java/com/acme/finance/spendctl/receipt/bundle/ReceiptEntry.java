package com.acme.finance.spendctl.receipt.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a receipt entry and its current status. */
public final class ReceiptEntry {
    private String code;
    private final String name;
    private final int batchSize;
    private final boolean active;
    private double rate;
    private int createdAt;
    private String currency;
    private ReceiptEntryStatus status;

    public ReceiptEntry(
            String code,
            String name,
            int batchSize,
            boolean active,
            double rate,
            int createdAt,
            String currency,
            ReceiptEntryStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.active = active;
        this.rate = rate;
        this.createdAt = createdAt;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isActive() {
        return active;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public ReceiptEntryStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptEntryStatus status) {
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

    public boolean canMoveTo(ReceiptEntryStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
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
                return next == ReceiptEntryStatus.REOPENED;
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

    public void moveTo(ReceiptEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "receipt entry", code);
    }

    public double effectiveTotal() {
        return Math.round(rate * (double) createdAt * 100.0) / 100.0;
    }

    public ReceiptEntry copy() {
        return new ReceiptEntry(code, name, batchSize, active, rate, createdAt, currency, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
