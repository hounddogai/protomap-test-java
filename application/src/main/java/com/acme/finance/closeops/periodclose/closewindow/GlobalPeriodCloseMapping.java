package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.text.Text;

/** A global period close mapping. Its code is unique within a tenant. */
public final class GlobalPeriodCloseMapping {
    private String code;
    private final String title;
    private final String segment;
    private int quantity;
    private final boolean active;
    private final double maximum;
    private final String summary;
    private int startsAt;
    private final String channel;
    private GlobalPeriodCloseMappingStatus status;

    public GlobalPeriodCloseMapping(
            String code,
            String title,
            String segment,
            int quantity,
            boolean active,
            double maximum,
            String summary,
            int startsAt,
            String channel,
            GlobalPeriodCloseMappingStatus status) {
        this.code = code;
        this.title = title;
        this.segment = segment;
        this.quantity = quantity;
        this.active = active;
        this.maximum = maximum;
        this.summary = summary;
        this.startsAt = startsAt;
        this.channel = channel;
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

    public String getSegment() {
        return segment;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isActive() {
        return active;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getSummary() {
        return summary;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getChannel() {
        return channel;
    }

    public GlobalPeriodCloseMappingStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalPeriodCloseMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalPeriodCloseMappingStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == GlobalPeriodCloseMappingStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == GlobalPeriodCloseMappingStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(GlobalPeriodCloseMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global period close mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "global period close mapping", code);
    }

    public double adjustedLoad() {
        return Math.round((maximum + (double) startsAt) * 100.0) / 100.0;
    }

    public GlobalPeriodCloseMapping copy() {
        return new GlobalPeriodCloseMapping(
                code,
                title,
                segment,
                quantity,
                active,
                maximum,
                summary,
                startsAt,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
