package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.text.Text;

/** A lenient filing group as the filing team keeps it. */
public final class LenientFilingGroup {
    private final String code;
    private final String title;
    private final int graceDays;
    private final int priority;
    private final double interestRate;
    private final String channel;
    private LenientFilingGroupStatus status;

    public LenientFilingGroup(
            String code,
            String title,
            int graceDays,
            int priority,
            double interestRate,
            String channel,
            LenientFilingGroupStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.priority = priority;
        this.interestRate = interestRate;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getPriority() {
        return priority;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getChannel() {
        return channel;
    }

    public LenientFilingGroupStatus getStatus() {
        return status;
    }

    public void setStatus(LenientFilingGroupStatus status) {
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

    public boolean canMoveTo(LenientFilingGroupStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LenientFilingGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient filing group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedVolume() {
        return Math.round((interestRate + (double) graceDays) * 100.0) / 100.0;
    }

    public LenientFilingGroup copy() {
        return new LenientFilingGroup(code, title, graceDays, priority, interestRate, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
