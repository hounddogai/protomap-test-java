package com.acme.finance.fpna.driver.ledger;

import com.acme.finance.kit.text.Text;

/** A driver ledger as the driver team keeps it. */
public final class DriverLedger {
    private final String code;
    private final String label;
    private int createdAt;
    private final double threshold;
    private final String currency;
    private final double maximum;
    private final int priority;
    private final String description;
    private final double rate;
    private DriverLedgerStatus status;

    public DriverLedger(
            String code,
            String label,
            int createdAt,
            double threshold,
            String currency,
            double maximum,
            int priority,
            String description,
            double rate,
            DriverLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.threshold = threshold;
        this.currency = currency;
        this.maximum = maximum;
        this.priority = priority;
        this.description = description;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getCurrency() {
        return currency;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getPriority() {
        return priority;
    }

    public String getDescription() {
        return description;
    }

    public double getRate() {
        return rate;
    }

    public DriverLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(DriverLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DriverLedgerStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == DriverLedgerStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == DriverLedgerStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(DriverLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "driver ledger", code);
    }

    public double weightedValue() {
        return Math.round(maximum * rate * 100.0) / 100.0;
    }

    public DriverLedger copy() {
        return new DriverLedger(
                code,
                label,
                createdAt,
                threshold,
                currency,
                maximum,
                priority,
                description,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
