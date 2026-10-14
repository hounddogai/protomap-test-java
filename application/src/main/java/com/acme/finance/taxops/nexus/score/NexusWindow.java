package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.text.Text;

/** A nexus window as the nexus team keeps it. */
public final class NexusWindow {
    private final String code;
    private final String title;
    private final String reviewer;
    private int endsAt;
    private final int priority;
    private final String phone;
    private final int windowDays;
    private final double approvalLimit;
    private final double taxRate;
    private final String channel;
    private final double minimum;
    private NexusWindowStatus status;

    public NexusWindow(
            String code,
            String title,
            String reviewer,
            int endsAt,
            int priority,
            String phone,
            int windowDays,
            double approvalLimit,
            double taxRate,
            String channel,
            double minimum,
            NexusWindowStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.endsAt = endsAt;
        this.priority = priority;
        this.phone = phone;
        this.windowDays = windowDays;
        this.approvalLimit = approvalLimit;
        this.taxRate = taxRate;
        this.channel = channel;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getPriority() {
        return priority;
    }

    public String getPhone() {
        return phone;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getChannel() {
        return channel;
    }

    public double getMinimum() {
        return minimum;
    }

    public NexusWindowStatus getStatus() {
        return status;
    }

    public void setStatus(NexusWindowStatus status) {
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

    public boolean canMoveTo(NexusWindowStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == NexusWindowStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == NexusWindowStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(NexusWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedExposure() {
        return Math.round((taxRate + minimum) * 100.0) / 100.0;
    }

    public NexusWindow copy() {
        return new NexusWindow(
                code,
                title,
                reviewer,
                endsAt,
                priority,
                phone,
                windowDays,
                approvalLimit,
                taxRate,
                channel,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
