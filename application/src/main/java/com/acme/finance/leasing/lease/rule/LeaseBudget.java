package com.acme.finance.leasing.lease.rule;

import com.acme.finance.kit.text.Text;

/** The record of a lease budget and its current status. */
public final class LeaseBudget {
    private String code;
    private String title;
    private final String channel;
    private String ownerId;
    private final String label;
    private int startsAt;
    private LeaseBudgetStatus status;

    public LeaseBudget(
            String code,
            String title,
            String channel,
            String ownerId,
            String label,
            int startsAt,
            LeaseBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.ownerId = ownerId;
        this.label = label;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getChannel() {
        return channel;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getLabel() {
        return label;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public LeaseBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseBudgetStatus status) {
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

    public boolean canMoveTo(LeaseBudgetStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LeaseBudgetStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LeaseBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return (double) startsAt;
    }

    public LeaseBudget copy() {
        return new LeaseBudget(code, title, channel, ownerId, label, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
