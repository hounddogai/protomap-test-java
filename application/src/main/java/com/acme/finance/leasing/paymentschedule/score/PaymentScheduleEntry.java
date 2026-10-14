package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.kit.text.Text;

/** A payment schedule entry as the payment schedule team keeps it. */
public final class PaymentScheduleEntry {
    private final String code;
    private String name;
    private double taxRate;
    private double threshold;
    private final String channel;
    private String source;
    private PaymentScheduleEntryStatus status;

    public PaymentScheduleEntry(
            String code,
            String name,
            double taxRate,
            double threshold,
            String channel,
            String source,
            PaymentScheduleEntryStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.threshold = threshold;
        this.channel = channel;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getChannel() {
        return channel;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public PaymentScheduleEntryStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleEntryStatus status) {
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

    public boolean canMoveTo(PaymentScheduleEntryStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == PaymentScheduleEntryStatus.RUNNING;
            }
            case RUNNING -> {
                return next == PaymentScheduleEntryStatus.FAILED;
            }
            case DONE -> {
                return next == PaymentScheduleEntryStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "payment schedule entry", code);
    }

    public double projectedValue() {
        return Math.round((threshold - taxRate) * 100.0) / 100.0;
    }

    public PaymentScheduleEntry copy() {
        return new PaymentScheduleEntry(code, name, taxRate, threshold, channel, source, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
