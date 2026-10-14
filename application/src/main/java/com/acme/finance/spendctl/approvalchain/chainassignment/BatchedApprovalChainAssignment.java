package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.text.Text;

/** The record of a batched approval chain assignment and its current status. */
public final class BatchedApprovalChainAssignment {
    private final String code;
    private String name;
    private final int durationMinutes;
    private final String segment;
    private final boolean archived;
    private int valueDate;
    private String ledgerCode;
    private final int retries;
    private final String description;
    private final String channel;
    private BatchedApprovalChainAssignmentStatus status;

    public BatchedApprovalChainAssignment(
            String code,
            String name,
            int durationMinutes,
            String segment,
            boolean archived,
            int valueDate,
            String ledgerCode,
            int retries,
            String description,
            String channel,
            BatchedApprovalChainAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.segment = segment;
        this.archived = archived;
        this.valueDate = valueDate;
        this.ledgerCode = ledgerCode;
        this.retries = retries;
        this.description = description;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getSegment() {
        return segment;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getRetries() {
        return retries;
    }

    public String getDescription() {
        return description;
    }

    public String getChannel() {
        return channel;
    }

    public BatchedApprovalChainAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedApprovalChainAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedApprovalChainAssignmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == BatchedApprovalChainAssignmentStatus.COMPLETED || next == BatchedApprovalChainAssignmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == BatchedApprovalChainAssignmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(BatchedApprovalChainAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched approval chain assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveValue() {
        return Math.round((double) durationMinutes * (double) retries * 100.0) / 100.0;
    }

    public BatchedApprovalChainAssignment copy() {
        return new BatchedApprovalChainAssignment(
                code,
                name,
                durationMinutes,
                segment,
                archived,
                valueDate,
                ledgerCode,
                retries,
                description,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
