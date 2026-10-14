package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.text.Text;

/** One capital call request, with what the planners need to act on it. */
public final class CapitalCallRequest {
    private final String code;
    private final String title;
    private final double ceiling;
    private final double rate;
    private final String channel;
    private final String timezone;
    private final String reviewer;
    private CapitalCallRequestStatus status;

    public CapitalCallRequest(
            String code,
            String title,
            double ceiling,
            double rate,
            String channel,
            String timezone,
            String reviewer,
            CapitalCallRequestStatus status) {
        this.code = code;
        this.title = title;
        this.ceiling = ceiling;
        this.rate = rate;
        this.channel = channel;
        this.timezone = timezone;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getRate() {
        return rate;
    }

    public String getChannel() {
        return channel;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getReviewer() {
        return reviewer;
    }

    public CapitalCallRequestStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CapitalCallRequestStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CapitalCallRequestStatus.PENDING || next == CapitalCallRequestStatus.ACTIVE;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == CapitalCallRequestStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedVolume() {
        return Math.round((ceiling - rate) * 100.0) / 100.0;
    }

    public CapitalCallRequest copy() {
        return new CapitalCallRequest(code, title, ceiling, rate, channel, timezone, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
