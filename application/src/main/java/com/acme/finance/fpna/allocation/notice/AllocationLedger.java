package com.acme.finance.fpna.allocation.notice;

import com.acme.finance.kit.text.Text;

/** The record of a allocation ledger and its current status. */
public final class AllocationLedger {
    private String code;
    private String title;
    private final String label;
    private int startsAt;
    private final int durationMinutes;
    private double interestRate;
    private final double minimum;
    private String notes;
    private AllocationLedgerStatus status;

    public AllocationLedger(
            String code,
            String title,
            String label,
            int startsAt,
            int durationMinutes,
            double interestRate,
            double minimum,
            String notes,
            AllocationLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.label = label;
        this.startsAt = startsAt;
        this.durationMinutes = durationMinutes;
        this.interestRate = interestRate;
        this.minimum = minimum;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLabel() {
        return label;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public AllocationLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationLedgerStatus status) {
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

    public boolean canMoveTo(AllocationLedgerStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == AllocationLedgerStatus.READY || next == AllocationLedgerStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == AllocationLedgerStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AllocationLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double netValue() {
        return Math.round(((double) durationMinutes + minimum) * 100.0) / 100.0;
    }

    public AllocationLedger copy() {
        return new AllocationLedger(
                code,
                title,
                label,
                startsAt,
                durationMinutes,
                interestRate,
                minimum,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
