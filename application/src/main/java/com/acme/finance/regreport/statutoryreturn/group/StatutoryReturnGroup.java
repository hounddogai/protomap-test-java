package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.kit.text.Text;

/** A statutory return group. Its code is unique within a tenant. */
public final class StatutoryReturnGroup {
    private final String code;
    private final String label;
    private final String glAccount;
    private final String channel;
    private final String phone;
    private final double ratio;
    private final int graceDays;
    private final int quantity;
    private final int windowDays;
    private final int priority;
    private final double minimum;
    private StatutoryReturnGroupStatus status;

    public StatutoryReturnGroup(
            String code,
            String label,
            String glAccount,
            String channel,
            String phone,
            double ratio,
            int graceDays,
            int quantity,
            int windowDays,
            int priority,
            double minimum,
            StatutoryReturnGroupStatus status) {
        this.code = code;
        this.label = label;
        this.glAccount = glAccount;
        this.channel = channel;
        this.phone = phone;
        this.ratio = ratio;
        this.graceDays = graceDays;
        this.quantity = quantity;
        this.windowDays = windowDays;
        this.priority = priority;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getChannel() {
        return channel;
    }

    public String getPhone() {
        return phone;
    }

    public double getRatio() {
        return ratio;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getPriority() {
        return priority;
    }

    public double getMinimum() {
        return minimum;
    }

    public StatutoryReturnGroupStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnGroupStatus status) {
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

    public boolean canMoveTo(StatutoryReturnGroupStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == StatutoryReturnGroupStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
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

    public void moveTo(StatutoryReturnGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round(((double) priority - (double) quantity) * 100.0) / 100.0;
    }

    public StatutoryReturnGroup copy() {
        return new StatutoryReturnGroup(
                code,
                label,
                glAccount,
                channel,
                phone,
                ratio,
                graceDays,
                quantity,
                windowDays,
                priority,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
