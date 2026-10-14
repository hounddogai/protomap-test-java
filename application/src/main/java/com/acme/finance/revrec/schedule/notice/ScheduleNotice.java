package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.kit.text.Text;

/** The record of a schedule notice and its current status. */
public final class ScheduleNotice {
    private final String code;
    private final String name;
    private final double score;
    private final double margin;
    private final String summary;
    private final int valueDate;
    private final String channel;
    private int revision;
    private final String segment;
    private final String checksum;
    private final int quantity;
    private ScheduleNoticeStatus status;

    public ScheduleNotice(
            String code,
            String name,
            double score,
            double margin,
            String summary,
            int valueDate,
            String channel,
            int revision,
            String segment,
            String checksum,
            int quantity,
            ScheduleNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.margin = margin;
        this.summary = summary;
        this.valueDate = valueDate;
        this.channel = channel;
        this.revision = revision;
        this.segment = segment;
        this.checksum = checksum;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    public double getMargin() {
        return margin;
    }

    public String getSummary() {
        return summary;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getChannel() {
        return channel;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getSegment() {
        return segment;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getQuantity() {
        return quantity;
    }

    public ScheduleNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleNoticeStatus status) {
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

    public boolean canMoveTo(ScheduleNoticeStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ScheduleNoticeStatus.RESOLVED || next == ScheduleNoticeStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ScheduleNoticeStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "schedule notice", code);
    }

    public double netValue() {
        return Math.round((margin + score) * 100.0) / 100.0;
    }

    public ScheduleNotice copy() {
        return new ScheduleNotice(
                code,
                name,
                score,
                margin,
                summary,
                valueDate,
                channel,
                revision,
                segment,
                checksum,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
