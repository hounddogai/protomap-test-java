package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.text.Text;

/** The record of a capped payment schedule slot and its current status. */
public final class CappedPaymentScheduleSlot {
    private final String code;
    private final String name;
    private final String source;
    private final double interestRate;
    private int revision;
    private CappedPaymentScheduleSlotStatus status;

    public CappedPaymentScheduleSlot(
            String code,
            String name,
            String source,
            double interestRate,
            int revision,
            CappedPaymentScheduleSlotStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.interestRate = interestRate;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSource() {
        return source;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public CappedPaymentScheduleSlotStatus getStatus() {
        return status;
    }

    public void setStatus(CappedPaymentScheduleSlotStatus status) {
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

    public boolean canMoveTo(CappedPaymentScheduleSlotStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedPaymentScheduleSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped payment schedule slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netLoad() {
        return Math.round(((double) revision - interestRate) * 100.0) / 100.0;
    }

    public CappedPaymentScheduleSlot copy() {
        return new CappedPaymentScheduleSlot(code, name, source, interestRate, revision, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
