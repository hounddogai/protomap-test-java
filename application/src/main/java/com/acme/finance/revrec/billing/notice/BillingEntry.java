package com.acme.finance.revrec.billing.notice;

import com.acme.finance.kit.text.Text;

/** A billing entry as the billing team keeps it. */
public final class BillingEntry {
    private String code;
    private String label;
    private final double interestRate;
    private int updatedAt;
    private final String source;
    private String counterparty;
    private BillingEntryStatus status;

    public BillingEntry(
            String code,
            String label,
            double interestRate,
            int updatedAt,
            String source,
            String counterparty,
            BillingEntryStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.updatedAt = updatedAt;
        this.source = source;
        this.counterparty = counterparty;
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

    public double getInterestRate() {
        return interestRate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getSource() {
        return source;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public BillingEntryStatus getStatus() {
        return status;
    }

    public void setStatus(BillingEntryStatus status) {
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

    public boolean canMoveTo(BillingEntryStatus next) {
        switch (status) {
            case IDLE -> {
                return next == BillingEntryStatus.DRAINING || next == BillingEntryStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == BillingEntryStatus.DRAINING || next == BillingEntryStatus.STOPPED;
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

    public void moveTo(BillingEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "billing entry", code);
    }

    public double projectedLoad() {
        return Math.round(((double) updatedAt - interestRate) * 100.0) / 100.0;
    }

    public BillingEntry copy() {
        return new BillingEntry(code, label, interestRate, updatedAt, source, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
