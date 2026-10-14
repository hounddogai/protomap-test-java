package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.text.Text;

/** The record of a renewal notice and its current status. */
public final class RenewalNotice {
    private final String code;
    private final String title;
    private final String channel;
    private int endsAt;
    private final String summary;
    private final double fxRate;
    private final boolean pinned;
    private RenewalNoticeStatus status;

    public RenewalNotice(
            String code,
            String title,
            String channel,
            int endsAt,
            String summary,
            double fxRate,
            boolean pinned,
            RenewalNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.endsAt = endsAt;
        this.summary = summary;
        this.fxRate = fxRate;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getChannel() {
        return channel;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getSummary() {
        return summary;
    }

    public double getFxRate() {
        return fxRate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public RenewalNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalNoticeStatus status) {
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

    public boolean canMoveTo(RenewalNoticeStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == RenewalNoticeStatus.REOPENED || next == RenewalNoticeStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == RenewalNoticeStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RenewalNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "renewal notice", code);
    }

    public double adjustedValue() {
        return Math.round((fxRate + (double) endsAt) * 100.0) / 100.0;
    }

    public RenewalNotice copy() {
        return new RenewalNotice(code, title, channel, endsAt, summary, fxRate, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
