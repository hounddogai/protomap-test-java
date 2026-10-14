package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.text.Text;

/** The record of a deferral template and its current status. */
public final class DeferralTemplate {
    private final String code;
    private String name;
    private String channel;
    private String unit;
    private final int bookingDate;
    private final String segment;
    private double minimum;
    private final double weight;
    private DeferralTemplateStatus status;

    public DeferralTemplate(
            String code,
            String name,
            String channel,
            String unit,
            int bookingDate,
            String segment,
            double minimum,
            double weight,
            DeferralTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.unit = unit;
        this.bookingDate = bookingDate;
        this.segment = segment;
        this.minimum = minimum;
        this.weight = weight;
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

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getSegment() {
        return segment;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getWeight() {
        return weight;
    }

    public DeferralTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DeferralTemplateStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == DeferralTemplateStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(DeferralTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "deferral template", code);
    }

    public double adjustedTotal() {
        return Math.round((minimum - weight) * 100.0) / 100.0;
    }

    public DeferralTemplate copy() {
        return new DeferralTemplate(code, name, channel, unit, bookingDate, segment, minimum, weight, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
