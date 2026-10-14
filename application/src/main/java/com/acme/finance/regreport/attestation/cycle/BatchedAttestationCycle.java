package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a batched attestation cycle and its current status. */
public final class BatchedAttestationCycle {
    private final String code;
    private String label;
    private final boolean approved;
    private final boolean active;
    private final int sequence;
    private String channel;
    private String unit;
    private double threshold;
    private BatchedAttestationCycleStatus status;

    public BatchedAttestationCycle(
            String code,
            String label,
            boolean approved,
            boolean active,
            int sequence,
            String channel,
            String unit,
            double threshold,
            BatchedAttestationCycleStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.active = active;
        this.sequence = sequence;
        this.channel = channel;
        this.unit = unit;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isActive() {
        return active;
    }

    public int getSequence() {
        return sequence;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public BatchedAttestationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedAttestationCycleStatus status) {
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

    public boolean canMoveTo(BatchedAttestationCycleStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == BatchedAttestationCycleStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(BatchedAttestationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched attestation cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedLoad() {
        return Math.round((threshold + (double) sequence) * 100.0) / 100.0;
    }

    public BatchedAttestationCycle copy() {
        return new BatchedAttestationCycle(code, label, approved, active, sequence, channel, unit, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
