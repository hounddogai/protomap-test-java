package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled payment schedule proposal and its current status. */
public final class ScheduledPaymentScheduleProposal {
    private String code;
    private String name;
    private final int batchSize;
    private final int sequence;
    private int limit;
    private String notes;
    private ScheduledPaymentScheduleProposalStatus status;

    public ScheduledPaymentScheduleProposal(
            String code,
            String name,
            int batchSize,
            int sequence,
            int limit,
            String notes,
            ScheduledPaymentScheduleProposalStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.sequence = sequence;
        this.limit = limit;
        this.notes = notes;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getSequence() {
        return sequence;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public ScheduledPaymentScheduleProposalStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledPaymentScheduleProposalStatus status) {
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

    public boolean canMoveTo(ScheduledPaymentScheduleProposalStatus next) {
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
                return next == ScheduledPaymentScheduleProposalStatus.READY || next == ScheduledPaymentScheduleProposalStatus.DRAINING;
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

    public void moveTo(ScheduledPaymentScheduleProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled payment schedule proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled payment schedule proposal", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) batchSize - (double) sequence) * 100.0) / 100.0;
    }

    public ScheduledPaymentScheduleProposal copy() {
        return new ScheduledPaymentScheduleProposal(code, name, batchSize, sequence, limit, notes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
