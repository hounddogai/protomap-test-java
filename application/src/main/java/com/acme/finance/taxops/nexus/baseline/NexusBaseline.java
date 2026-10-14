package com.acme.finance.taxops.nexus.baseline;

import com.acme.finance.kit.text.Text;

/** A nexus baseline. Its code is unique within a tenant. */
public final class NexusBaseline {
    private final String code;
    private String title;
    private final String contactEmail;
    private String channel;
    private final String label;
    private final String segment;
    private final int priority;
    private final String reviewer;
    private int revision;
    private final double maximum;
    private double discount;
    private NexusBaselineStatus status;

    public NexusBaseline(
            String code,
            String title,
            String contactEmail,
            String channel,
            String label,
            String segment,
            int priority,
            String reviewer,
            int revision,
            double maximum,
            double discount,
            NexusBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.channel = channel;
        this.label = label;
        this.segment = segment;
        this.priority = priority;
        this.reviewer = reviewer;
        this.revision = revision;
        this.maximum = maximum;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getLabel() {
        return label;
    }

    public String getSegment() {
        return segment;
    }

    public int getPriority() {
        return priority;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public NexusBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(NexusBaselineStatus status) {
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

    public boolean canMoveTo(NexusBaselineStatus next) {
        switch (status) {
            case IDLE -> {
                return next == NexusBaselineStatus.READY || next == NexusBaselineStatus.DRAINING;
            }
            case WARMING -> {
                return next == NexusBaselineStatus.DRAINING || next == NexusBaselineStatus.STOPPED;
            }
            case READY -> {
                return next == NexusBaselineStatus.STOPPED;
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

    public void moveTo(NexusBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveVolume() {
        return Math.round(((double) priority + discount) * 100.0) / 100.0;
    }

    public NexusBaseline copy() {
        return new NexusBaseline(
                code,
                title,
                contactEmail,
                channel,
                label,
                segment,
                priority,
                reviewer,
                revision,
                maximum,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
