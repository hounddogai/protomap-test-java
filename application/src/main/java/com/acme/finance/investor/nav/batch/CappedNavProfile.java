package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.text.Text;

/** The record of a capped nav profile and its current status. */
public final class CappedNavProfile {
    private String code;
    private String name;
    private final double minimum;
    private final double margin;
    private String channel;
    private CappedNavProfileStatus status;

    public CappedNavProfile(
            String code,
            String name,
            double minimum,
            double margin,
            String channel,
            CappedNavProfileStatus status) {
        this.code = code;
        this.name = name;
        this.minimum = minimum;
        this.margin = margin;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getMargin() {
        return margin;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public CappedNavProfileStatus getStatus() {
        return status;
    }

    public void setStatus(CappedNavProfileStatus status) {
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

    public boolean canMoveTo(CappedNavProfileStatus next) {
        switch (status) {
            case NEW -> {
                return next == CappedNavProfileStatus.DONE || next == CappedNavProfileStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == CappedNavProfileStatus.FAILED;
            }
            case DONE -> {
                return next == CappedNavProfileStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CappedNavProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped nav profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "capped nav profile", code);
    }

    public double weightedValue() {
        return Math.round((minimum + margin) * 100.0) / 100.0;
    }

    public CappedNavProfile copy() {
        return new CappedNavProfile(code, name, minimum, margin, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
