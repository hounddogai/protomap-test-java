package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a nexus adjustment and its current status. */
public final class NexusAdjustment {
    private String code;
    private String label;
    private final String fiscalPeriod;
    private String channel;
    private final boolean archived;
    private final double score;
    private NexusAdjustmentStatus status;

    public NexusAdjustment(
            String code,
            String label,
            String fiscalPeriod,
            String channel,
            boolean archived,
            double score,
            NexusAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.channel = channel;
        this.archived = archived;
        this.score = score;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getScore() {
        return score;
    }

    public NexusAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(NexusAdjustmentStatus status) {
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

    public boolean canMoveTo(NexusAdjustmentStatus next) {
        switch (status) {
            case IDLE -> {
                return next == NexusAdjustmentStatus.STOPPED;
            }
            case WARMING -> {
                return next == NexusAdjustmentStatus.READY || next == NexusAdjustmentStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == NexusAdjustmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(NexusAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "nexus adjustment", code);
    }

    public double measuredValue() {
        return score;
    }

    public NexusAdjustment copy() {
        return new NexusAdjustment(code, label, fiscalPeriod, channel, archived, score, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
