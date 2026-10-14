package com.acme.finance.leasing.paymentschedule.slot;

import com.acme.finance.kit.text.Text;

/** The record of a payment schedule slot and its current status. */
public final class PaymentScheduleSlot {
    private String code;
    private final String name;
    private final double taxRate;
    private String channel;
    private double ratio;
    private final String ownerId;
    private int tenorDays;
    private final String title;
    private PaymentScheduleSlotStatus status;

    public PaymentScheduleSlot(
            String code,
            String name,
            double taxRate,
            String channel,
            double ratio,
            String ownerId,
            int tenorDays,
            String title,
            PaymentScheduleSlotStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.channel = channel;
        this.ratio = ratio;
        this.ownerId = ownerId;
        this.tenorDays = tenorDays;
        this.title = title;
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

    public double getTaxRate() {
        return taxRate;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getTitle() {
        return title;
    }

    public PaymentScheduleSlotStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleSlotStatus status) {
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

    public boolean canMoveTo(PaymentScheduleSlotStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PaymentScheduleSlotStatus.REVOKED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedTotal() {
        return Math.round(((double) tenorDays - taxRate) * 100.0) / 100.0;
    }

    public PaymentScheduleSlot copy() {
        return new PaymentScheduleSlot(code, name, taxRate, channel, ratio, ownerId, tenorDays, title, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
