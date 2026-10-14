package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.text.Text;

/** A weighted nav threshold as the nav team keeps it. */
public final class WeightedNavThreshold {
    private final String code;
    private final String label;
    private String title;
    private final int limit;
    private String name;
    private int sequence;
    private final double exposure;
    private final String channel;
    private final int valueDate;
    private int revision;
    private WeightedNavThresholdStatus status;

    public WeightedNavThreshold(
            String code,
            String label,
            String title,
            int limit,
            String name,
            int sequence,
            double exposure,
            String channel,
            int valueDate,
            int revision,
            WeightedNavThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.limit = limit;
        this.name = name;
        this.sequence = sequence;
        this.exposure = exposure;
        this.channel = channel;
        this.valueDate = valueDate;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getLimit() {
        return limit;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getExposure() {
        return exposure;
    }

    public String getChannel() {
        return channel;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public WeightedNavThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedNavThresholdStatus status) {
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

    public boolean canMoveTo(WeightedNavThresholdStatus next) {
        switch (status) {
            case OPEN -> {
                return next == WeightedNavThresholdStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == WeightedNavThresholdStatus.RESOLVED || next == WeightedNavThresholdStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == WeightedNavThresholdStatus.REOPENED || next == WeightedNavThresholdStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == WeightedNavThresholdStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(WeightedNavThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted nav threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round(((double) limit - (double) valueDate) * 100.0) / 100.0;
    }

    public WeightedNavThreshold copy() {
        return new WeightedNavThreshold(
                code,
                label,
                title,
                limit,
                name,
                sequence,
                exposure,
                channel,
                valueDate,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
