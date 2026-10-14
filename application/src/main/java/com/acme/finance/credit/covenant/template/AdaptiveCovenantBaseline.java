package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.text.Text;

/** One adaptive covenant baseline, with what the planners need to act on it. */
public final class AdaptiveCovenantBaseline {
    private final String code;
    private final String title;
    private double minimum;
    private final int capacity;
    private String ledgerCode;
    private String channel;
    private int createdAt;
    private final int startsAt;
    private final String notes;
    private AdaptiveCovenantBaselineStatus status;

    public AdaptiveCovenantBaseline(
            String code,
            String title,
            double minimum,
            int capacity,
            String ledgerCode,
            String channel,
            int createdAt,
            int startsAt,
            String notes,
            AdaptiveCovenantBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.capacity = capacity;
        this.ledgerCode = ledgerCode;
        this.channel = channel;
        this.createdAt = createdAt;
        this.startsAt = startsAt;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public String getNotes() {
        return notes;
    }

    public AdaptiveCovenantBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveCovenantBaselineStatus status) {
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

    public boolean canMoveTo(AdaptiveCovenantBaselineStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == AdaptiveCovenantBaselineStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveCovenantBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive covenant baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedLoad() {
        return Math.round((double) createdAt * minimum * 100.0) / 100.0;
    }

    public AdaptiveCovenantBaseline copy() {
        return new AdaptiveCovenantBaseline(
                code,
                title,
                minimum,
                capacity,
                ledgerCode,
                channel,
                createdAt,
                startsAt,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
