package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a nexus threshold and its current status. */
public final class NexusThreshold {
    private final String code;
    private final String label;
    private final String timezone;
    private final String checksum;
    private final boolean visible;
    private final double score;
    private NexusThresholdStatus status;

    public NexusThreshold(
            String code,
            String label,
            String timezone,
            String checksum,
            boolean visible,
            double score,
            NexusThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.checksum = checksum;
        this.visible = visible;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getChecksum() {
        return checksum;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getScore() {
        return score;
    }

    public NexusThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(NexusThresholdStatus status) {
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

    public boolean canMoveTo(NexusThresholdStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == NexusThresholdStatus.REJECTED || next == NexusThresholdStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == NexusThresholdStatus.REJECTED || next == NexusThresholdStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == NexusThresholdStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(NexusThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "nexus threshold", code);
    }

    public double measuredValue() {
        return score;
    }

    public NexusThreshold copy() {
        return new NexusThreshold(code, label, timezone, checksum, visible, score, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
