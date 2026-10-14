package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.text.Text;

/** A scheduled period close claim. Its code is unique within a tenant. */
public final class ScheduledPeriodCloseClaim {
    private final String code;
    private final String name;
    private final double cost;
    private final String source;
    private final double rate;
    private final int sequence;
    private final String invoiceRef;
    private ScheduledPeriodCloseClaimStatus status;

    public ScheduledPeriodCloseClaim(
            String code,
            String name,
            double cost,
            String source,
            double rate,
            int sequence,
            String invoiceRef,
            ScheduledPeriodCloseClaimStatus status) {
        this.code = code;
        this.name = name;
        this.cost = cost;
        this.source = source;
        this.rate = rate;
        this.sequence = sequence;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public String getSource() {
        return source;
    }

    public double getRate() {
        return rate;
    }

    public int getSequence() {
        return sequence;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public ScheduledPeriodCloseClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledPeriodCloseClaimStatus status) {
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

    public boolean canMoveTo(ScheduledPeriodCloseClaimStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ScheduledPeriodCloseClaimStatus.DRAINING;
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

    public void moveTo(ScheduledPeriodCloseClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled period close claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled period close claim", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) sequence - cost) * 100.0) / 100.0;
    }

    public ScheduledPeriodCloseClaim copy() {
        return new ScheduledPeriodCloseClaim(code, name, cost, source, rate, sequence, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
