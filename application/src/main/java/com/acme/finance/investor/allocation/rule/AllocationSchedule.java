package com.acme.finance.investor.allocation.rule;

import com.acme.finance.kit.text.Text;

/** One allocation schedule, with what the planners need to act on it. */
public final class AllocationSchedule {
    private final String code;
    private final String label;
    private String channel;
    private final double approvalLimit;
    private String externalRef;
    private final double threshold;
    private final String ownerId;
    private int sequence;
    private int batchSize;
    private AllocationScheduleStatus status;

    public AllocationSchedule(
            String code,
            String label,
            String channel,
            double approvalLimit,
            String externalRef,
            double threshold,
            String ownerId,
            int sequence,
            int batchSize,
            AllocationScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.channel = channel;
        this.approvalLimit = approvalLimit;
        this.externalRef = externalRef;
        this.threshold = threshold;
        this.ownerId = ownerId;
        this.sequence = sequence;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public AllocationScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationScheduleStatus status) {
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

    public boolean canMoveTo(AllocationScheduleStatus next) {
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
                return next == AllocationScheduleStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == AllocationScheduleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AllocationScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedValue() {
        return Math.round((double) batchSize * (double) sequence * 100.0) / 100.0;
    }

    public AllocationSchedule copy() {
        return new AllocationSchedule(
                code,
                label,
                channel,
                approvalLimit,
                externalRef,
                threshold,
                ownerId,
                sequence,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
