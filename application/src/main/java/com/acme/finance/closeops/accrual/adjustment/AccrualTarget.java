package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.text.Text;

/** One accrual target, with what the planners need to act on it. */
public final class AccrualTarget {
    private final String code;
    private final String title;
    private final boolean pinned;
    private final String description;
    private final int retries;
    private String channel;
    private final String entityCode;
    private double threshold;
    private final int capacity;
    private int windowDays;
    private final double taxRate;
    private AccrualTargetStatus status;

    public AccrualTarget(
            String code,
            String title,
            boolean pinned,
            String description,
            int retries,
            String channel,
            String entityCode,
            double threshold,
            int capacity,
            int windowDays,
            double taxRate,
            AccrualTargetStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.description = description;
        this.retries = retries;
        this.channel = channel;
        this.entityCode = entityCode;
        this.threshold = threshold;
        this.capacity = capacity;
        this.windowDays = windowDays;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getDescription() {
        return description;
    }

    public int getRetries() {
        return retries;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public AccrualTargetStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualTargetStatus status) {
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

    public boolean canMoveTo(AccrualTargetStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == AccrualTargetStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AccrualTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netTotal() {
        return Math.round(taxRate * (double) windowDays * 100.0) / 100.0;
    }

    public AccrualTarget copy() {
        return new AccrualTarget(
                code,
                title,
                pinned,
                description,
                retries,
                channel,
                entityCode,
                threshold,
                capacity,
                windowDays,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
