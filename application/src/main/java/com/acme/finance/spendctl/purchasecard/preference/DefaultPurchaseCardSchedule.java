package com.acme.finance.spendctl.purchasecard.preference;

import com.acme.finance.kit.text.Text;

/** A default purchase card schedule as the purchase card team keeps it. */
public final class DefaultPurchaseCardSchedule {
    private final String code;
    private final String label;
    private final String channel;
    private final int sequence;
    private final double margin;
    private final String phone;
    private final String description;
    private final double rate;
    private final double interestRate;
    private DefaultPurchaseCardScheduleStatus status;

    public DefaultPurchaseCardSchedule(
            String code,
            String label,
            String channel,
            int sequence,
            double margin,
            String phone,
            String description,
            double rate,
            double interestRate,
            DefaultPurchaseCardScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.channel = channel;
        this.sequence = sequence;
        this.margin = margin;
        this.phone = phone;
        this.description = description;
        this.rate = rate;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChannel() {
        return channel;
    }

    public int getSequence() {
        return sequence;
    }

    public double getMargin() {
        return margin;
    }

    public String getPhone() {
        return phone;
    }

    public String getDescription() {
        return description;
    }

    public double getRate() {
        return rate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public DefaultPurchaseCardScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultPurchaseCardScheduleStatus status) {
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

    public boolean canMoveTo(DefaultPurchaseCardScheduleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == DefaultPurchaseCardScheduleStatus.DONE || next == DefaultPurchaseCardScheduleStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultPurchaseCardScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default purchase card schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "default purchase card schedule", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) sequence + margin) * 100.0) / 100.0;
    }

    public DefaultPurchaseCardSchedule copy() {
        return new DefaultPurchaseCardSchedule(
                code,
                label,
                channel,
                sequence,
                margin,
                phone,
                description,
                rate,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
